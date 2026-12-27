package com.friendlycraft.mod;

import com.friendlycraft.mod.auth.UnifiedAuthManager;
import com.friendlycraft.mod.migration.HostMigrationManager;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class FriendlyCraftMod implements ModInitializer {
    public static final String MOD_ID = "friendlycraft";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        LOGGER.info("Initializing FriendlyCraft...");
        UnifiedAuthManager.init();
        HostMigrationManager.init();
    }
}

