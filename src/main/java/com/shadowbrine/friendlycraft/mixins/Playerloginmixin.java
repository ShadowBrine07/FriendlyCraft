package com.friendlycraft.mod.migration;

import java.util.UUID;

public final class HostMigrationManager {
    public enum State {
        IDLE,
        HANDOFF_PENDING,
        RELAY_ACTIVE
    }

    private static State state = State.IDLE;
    private static UUID currentHostId;
    private static String worldVersionTag = "1.21.1";

    private HostMigrationManager() {}

    public static void init() {
        state = State.IDLE;
    }

    public static synchronized void startMigration(UUID newHostId, String versionTag) {
        currentHostId = newHostId;
        worldVersionTag = versionTag;
        state = State.HANDOFF_PENDING;
    }

    public static synchronized void markRelayActive() {
        if (currentHostId != null) {
            state = State.RELAY_ACTIVE;
        }
    }

    public static synchronized State getState() {
        return state;
    }

    public static synchronized UUID getCurrentHostId() {
        return currentHostId;
    }

    public static synchronized String getWorldVersionTag() {
        return worldVersionTag;
    }
}
