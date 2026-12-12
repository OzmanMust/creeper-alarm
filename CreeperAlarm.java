package com.kobeno.creeperalarm;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.monster.Creeper;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public final class CreeperAlarm implements ModInitializer {
    private static final int INTERVAL_TICKS = 20 * 30;
    private static final Map<UUID, Integer> PLAYER_TIMERS = new HashMap<>();

    @Override
    public void onInitialize() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                UUID playerId = player.getUUID();
                int remaining = PLAYER_TIMERS.getOrDefault(playerId, INTERVAL_TICKS) - 1;

                if (remaining <= 0) {
                    spawnCreeper(player);
                    remaining = INTERVAL_TICKS;
                }

                PLAYER_TIMERS.put(playerId, remaining);
            }

            // Remove timers for players who have left the server.
            PLAYER_TIMERS.keySet().removeIf(id ->
                    server.getPlayerList().getPlayer(id) == null
            );
        });
    }

    private static void spawnCreeper(ServerPlayer player) {
        ServerLevel level = player.serverLevel();

        Creeper creeper = EntityType.CREEPER.create(
                level,
                EntitySpawnReason.TRIGGERED
        );

        if (creeper == null) {
            return;
        }

        // Spawn at the player's feet, then make the creeper target them.
        creeper.moveTo(
                player.getX(),
                player.getY(),
                player.getZ(),
                player.getYRot(),
                0.0F
        );
        creeper.setTarget(player);
        level.addFreshEntity(creeper);
    }
}
