package com.friendlycraft.mod.auth;

import com.friendlycraft.mod.FriendlyCraftMod;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public final class UnifiedAuthManager {
    private static final Map<UUID, Boolean> AUTHENTICATED_PLAYERS = new ConcurrentHashMap<>();

    private UnifiedAuthManager() {
    }

    public static void init() {
        FriendlyCraftMod.LOGGER.info("UnifiedAuthManager initialized.");
    }

    public static void markAuthenticated(UUID playerUuid) {
        if (playerUuid != null) {
            AUTHENTICATED_PLAYERS.put(playerUuid, Boolean.TRUE);
        }
    }

    public static boolean isAuthenticated(UUID playerUuid) {
        return playerUuid != null && AUTHENTICATED_PLAYERS.getOrDefault(playerUuid, Boolean.FALSE);
    }

    public static void clearSession(UUID playerUuid) {
        if (playerUuid != null) {
            AUTHENTICATED_PLAYERS.remove(playerUuid);
        }
    }
}
