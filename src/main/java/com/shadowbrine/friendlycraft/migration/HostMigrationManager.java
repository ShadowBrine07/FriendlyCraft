package com.friendlycraft.mod.migration;

import java.util.UUID;

public final class HostMigrationManager {

    public enum State {
        IDLE,
        HANDOFF_PENDING,
        MIGRATING,
        COMPLETED
    }

    private static State state = State.IDLE;
    private static UUID currentHostId;
    private static String worldVersionTag = "1.21";

    private HostMigrationManager() {
    }

    public static void init() {
        state = State.IDLE;
    }

    public static synchronized void startMigration(UUID newHostId, String versionTag) {
        currentHostId = newHostId;
        worldVersionTag = versionTag;
        state = State.HANDOFF_PENDING;
    }

    public static synchronized void markMigrating() {
        state = State.MIGRATING;
    }

    public static synchronized void completeMigration() {
        state = State.COMPLETED;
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
