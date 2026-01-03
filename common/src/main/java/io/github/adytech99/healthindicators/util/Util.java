package io.github.adytech99.healthindicators.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;

import java.util.Objects;

public class Util {
    public static double truncate(double number, int places) {
        return Math.floor(number * Math.pow(10, places)) / Math.pow(10, places);
    }

    public static Entity getEntityFromName(ClientWorld world, String entity_name){
        for(Entity entity : world.getEntities()){
            if(entity.hasCustomName()) if(Objects.equals(entity.getCustomName().getLiteralString(), entity_name)) return entity;
            if(entity.isPlayer()) if(Objects.equals(entity.getDisplayName().getString(), entity_name)) return entity;
        }
        return null;
    }

    /**
     * Checks if the current server IP contains "hoplite" (case-insensitive)
     * @return true if on a hoplite server, false otherwise
     */
    public static boolean isOnHopliteServer() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null) return false;

        // Check if we're on a server (not singleplayer)
        if (client.getCurrentServerEntry() != null) {
            ServerInfo serverInfo = client.getCurrentServerEntry();
            String serverAddress = serverInfo.address;
            if (serverAddress != null && serverAddress.toLowerCase().contains("hoplite")) {
                return true;
            }
        }

        // Also check if connected to integrated server or multiplayer
        if (client.isInSingleplayer()) {
            return false;
        }

        return false;
    }
}
