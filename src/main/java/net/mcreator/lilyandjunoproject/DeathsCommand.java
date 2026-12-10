package net.mcreator.lilyandjunoproject;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.mojang.logging.LogUtils;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.RegisterCommandsEvent;
import org.slf4j.Logger;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@EventBusSubscriber(modid = "lily_and_juno_project")
public class DeathsCommand {

    private static final Logger LOGGER = LogUtils.getLogger();

    private static final String DB_URL = "https://lilyjunoproject-default-rtdb.firebaseio.com";
    private static final String AUTH = "hekVQCEpKNklBeEhwMIQhFmThrB6HwSSKQNnQQrT";

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    private record Entry(String name, long deaths) {}

    @SubscribeEvent
    public static void onRegisterCommands(RegisterCommandsEvent event) {
        event.getDispatcher().register(
                Commands.literal("deaths").executes(ctx -> run(ctx.getSource()))
        );
    }

    private static int run(CommandSourceStack source) {
        // Firebase returns the 10 highest "deaths" values; we sort them ourselves afterwards
        String url = DB_URL + "/deaths.json?orderBy=%22deaths%22&limitToLast=10"
                + (AUTH.isEmpty() ? "" : "&auth=" + AUTH);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .GET()
                .build();

        // Async so the server never freezes waiting on the network
        CLIENT.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(resp -> {
                    if (resp.statusCode() >= 300) {
                        LOGGER.warn("Firebase leaderboard fetch failed ({}): {}", resp.statusCode(), resp.body());
                        reply(source, List.of(Component.literal("Couldn't load the death leaderboard.")), true);
                        return;
                    }

                    List<Entry> entries = parse(resp.body());
                    List<Component> lines = new ArrayList<>();

                    if (entries.isEmpty()) {
                        lines.add(Component.literal("No deaths recorded yet."));
                    } else {
                        lines.add(Component.literal("--- Top Deaths ---"));
                        int rank = 1;
                        for (Entry e : entries) {
                            lines.add(Component.literal(rank + ". " + e.name() + " - " + e.deaths()));
                            rank++;
                        }
                    }
                    reply(source, lines, false);
                })
                .exceptionally(ex -> {
                    LOGGER.error("Firebase leaderboard error", ex);
                    reply(source, List.of(Component.literal("Couldn't reach the death database.")), true);
                    return null;
                });

        return 1;
    }

    // Messages must be sent from the server thread, not the HTTP thread
    private static void reply(CommandSourceStack source, List<Component> lines, boolean failure) {
        source.getServer().execute(() -> {
            for (Component line : lines) {
                if (failure) {
                    source.sendFailure(line);
                } else {
                    source.sendSuccess(() -> line, false);
                }
            }
        });
    }

    private static List<Entry> parse(String body) {
        List<Entry> list = new ArrayList<>();
        try {
            JsonElement root = JsonParser.parseString(body);
            if (!root.isJsonObject()) return list; // Firebase returns "null" when empty

            for (Map.Entry<String, JsonElement> e : root.getAsJsonObject().entrySet()) {
                if (!e.getValue().isJsonObject()) continue;
                JsonObject o = e.getValue().getAsJsonObject();
                String name = o.has("name") ? o.get("name").getAsString() : "Unknown";
                long deaths = o.has("deaths") ? o.get("deaths").getAsLong() : 0;
                list.add(new Entry(name, deaths));
            }
        } catch (Exception ex) {
            LOGGER.error("Couldn't parse leaderboard response", ex);
        }
        list.sort((a, b) -> Long.compare(b.deaths(), a.deaths()));
        return list;
    }
}