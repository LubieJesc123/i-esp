package pl.ironmc.iiesp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.Formatting;

import java.util.HashSet;
import java.util.Set;

public final class IIEspClient implements ClientModInitializer {
    private static final String AXE_TEAM_NAME = "iiesp_axe";
    private static final String BOW_TEAM_NAME = "iiesp_bow";
    private final Set<String> markedLastTick = new HashSet<>();

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::tick);
    }

    private void tick(MinecraftClient client) {
        if (client.world == null || client.player == null) return;

        Scoreboard scoreboard = client.world.getScoreboard();
        Team axeTeam = getOrCreateTeam(scoreboard, AXE_TEAM_NAME, Formatting.RED);
        Team bowTeam = getOrCreateTeam(scoreboard, BOW_TEAM_NAME, Formatting.GREEN);

        Set<String> markedNow = new HashSet<>();

        for (PlayerEntity target : client.world.getPlayers()) {
            if (target == client.player) continue;

            String name = target.getNameForScoreboard();
            boolean hasAxe = target.getMainHandStack().isOf(Items.GOLDEN_AXE);
            boolean hasBow = target.getMainHandStack().isOf(Items.BOW);

            if (hasAxe || hasBow) {
                target.setGlowing(true);
                Team wanted = hasAxe ? axeTeam : bowTeam;
                if (scoreboard.getScoreHolderTeam(name) != wanted) {
                    scoreboard.addScoreHolderToTeam(name, wanted);
                }
                markedNow.add(name);
            } else if (markedLastTick.contains(name)) {
                target.setGlowing(false);
                Team current = scoreboard.getScoreHolderTeam(name);
                if (current == axeTeam || current == bowTeam) {
                    scoreboard.clearTeam(name);
                }
            }
        }

        markedLastTick.clear();
        markedLastTick.addAll(markedNow);
    }

    private Team getOrCreateTeam(Scoreboard scoreboard, String name, Formatting color) {
        Team team = scoreboard.getTeam(name);
        if (team == null) {
            team = scoreboard.addTeam(name);
        }
        team.setColor(color);
        return team;
    }
}
