
package pl.ironmc.iiesp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.Formatting;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class IIEspClient implements ClientModInitializer {

    private final Map<UUID, Formatting> detected = new HashMap<>();

    private Object lastWorld;

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(MinecraftClient client) {

        if (client.world == null || client.player == null) {
            detected.clear();
            lastWorld = null;
            return;
        }

        if (lastWorld != client.world) {
            detected.clear();
            lastWorld = client.world;
        }

        Scoreboard scoreboard = client.world.getScoreboard();

        Team red = getTeam(scoreboard, "iiesp_red", Formatting.RED);
        Team green = getTeam(scoreboard, "iiesp_green", Formatting.GREEN);

        for (PlayerEntity player : client.world.getPlayers()) {

            if (player == client.player) continue;

            UUID uuid = player.getUuid();

            if (player.getMainHandStack().isOf(Items.GOLDEN_AXE)) {
                detected.put(uuid, Formatting.RED);
            }

            if (player.getMainHandStack().isOf(Items.BOW)) {
                detected.put(uuid, Formatting.GREEN);
            }

            Formatting color = detected.get(uuid);

            if (color == null) continue;

            Team team = color == Formatting.RED ? red : green;

            player.setGlowing(true);

            String name = player.getNameForScoreboard();

            if (scoreboard.getScoreHolderTeam(name) != team) {
                scoreboard.addScoreHolderToTeam(name, team);
            }
        }
    }

    private Team getTeam(Scoreboard scoreboard, String name, Formatting color) {

        Team team = scoreboard.getTeam(name);

        if (team == null) {
            team = scoreboard.addTeam(name);
        }

        team.setColor(color);

        return team;
    }
}
