package net.mcreator.lilyandjunoproject;

import com.mojang.logging.LogUtils;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDeathEvent;
import org.slf4j.Logger;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@EventBusSubscriber(modid = "lily_and_juno_project")
public class DeathCounter {

    private static final Logger LOGGER = LogUtils.getLogger();

    // Your Realtime Database URL, no trailing slash
    private static final String DB_URL = "https://lilyjunoproject-default-rtdb.firebaseio.com";
    // Database secret or auth token. Leave "" if your rules allow open writes (not recommended)
    private static final String AUTH = "hekVQCEpKNklBeEhwMIQhFmThrB6HwSSKQNnQQrT";

    private static final HttpClient CLIENT = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(5))
            .build();

    @SubscribeEvent
    public static void onPlayerDeath(LivingDeathEvent event) {
        if (!(event.getEntity() instanceof ServerPlayer player)) return;

        String uuid = player.getUUID().toString();
        String name = player.getName().getString().replace("\\", "\\\\").replace("\"", "\\\"");

        // ".sv" increment makes Firebase add 1 atomically, so no read-then-write race
        String json = "{\"name\":\"" + name + "\",\"deaths\":{\".sv\":{\"increment\":1}}}";

        String url = DB_URL + "/deaths/" + uuid + ".json" + (AUTH.isEmpty() ? "" : "?auth=" + AUTH);

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(10))
                .header("Content-Type", "application/json")
                .method("PATCH", HttpRequest.BodyPublishers.ofString(json))
                .build();

        // Async so the server tick thread never blocks on the network
        CLIENT.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenAccept(resp -> {
                    if (resp.statusCode() >= 300) {
                        LOGGER.warn("Firebase death update failed ({}): {}", resp.statusCode(), resp.body());
                    }
                })
                .exceptionally(ex -> {
                    LOGGER.error("Firebase death update error", ex);
                    return null;
                });
    }
}