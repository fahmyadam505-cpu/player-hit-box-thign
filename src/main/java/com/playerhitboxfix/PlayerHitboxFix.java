package com.playerhitboxfix;

import com.playerhitboxfix.core.PlayerHitboxFixConstants;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PlayerHitboxFix implements ModInitializer {
	public static final Logger LOGGER = LoggerFactory.getLogger(PlayerHitboxFixConstants.MOD_ID);

	@Override
	public void onInitialize() {
		if (!FabricLoader.getInstance().isModLoaded(PlayerHitboxFixConstants.REQUIRED_MOD_ID)) {
			for (String line : PlayerHitboxFixConstants.STARTUP_MISSING_DEPENDENCY_LOG) {
				LOGGER.error(line);
			}
			throw new RuntimeException(PlayerHitboxFixConstants.MISSING_DEPENDENCY_EXCEPTION);
		}

		LOGGER.info(PlayerHitboxFixConstants.LOADED_MESSAGE);
		LOGGER.info(PlayerHitboxFixConstants.BEHAVIOR_MESSAGE);
	}
}
