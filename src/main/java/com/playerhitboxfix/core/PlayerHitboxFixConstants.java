package com.playerhitboxfix.core;

public final class PlayerHitboxFixConstants {
	public static final String MOD_ID = "player-hitbox-fix";
	public static final String MOD_NAME = "Player Hitbox Fix";
	public static final String REQUIRED_MOD_ID = "duchessentials";
	public static final String REQUIRED_MOD_NAME = "Duch Essentials";

	public static final String[] STARTUP_MISSING_DEPENDENCY_LOG = {
		"===========================================",
		"Player Hitbox Fix wymaga moda Duch Essentials!",
		"Pobierz go i dodaj do modow, a nastepnie uruchom ponownie gre.",
		"==========================================="
	};
	public static final String MISSING_DEPENDENCY_EXCEPTION = "Brak wymaganego moda: Duch Essentials";
	public static final String LOADED_MESSAGE = "Player Hitbox Fix zaladowany!";
	public static final String BEHAVIOR_MESSAGE = "Gracz moze teraz stawiac pajeczyny poprzez hitbox!";

	private PlayerHitboxFixConstants() {
	}
}
