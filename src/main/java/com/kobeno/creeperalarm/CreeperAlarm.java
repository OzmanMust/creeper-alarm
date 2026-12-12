
package com.kobeno.creeperalarm;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.monster.Creeper;

public class CreeperAlarm implements ModInitializer {

    @Override
    public void onInitialize() {

        ServerTickEvents.END_SERVER_TICK.register(server -> {

            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                // Creeper alarm logic goes here
            }

        });
    }

    private static void spawnCreeper(ServerPlayer player) {

        ServerLevel level = (ServerLevel) player.level();

        Creeper creeper = EntityTypes.CREEPER.create(
            level,
            EntitySpawnReason.TRIGGERED
        );

        if (creeper == null) {
            return;
        }

        creeper.snapTo(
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
