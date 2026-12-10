# Player Hitbox Fix — Minecraft 26.2 port

Port of Duuchniuk's *Player Hitbox Fix* (1.21.11) to Minecraft 26.2 (unobfuscated, Mojang names, Java 25).
Lets you place cobwebs, rails and minecarts through a player/entity hitbox.

## Build
Needs JDK 25 and Gradle 9.x.

    gradle wrapper        # once, to generate ./gradlew
    ./gradlew build       # jar ends up in build/libs/

Or push this folder to a GitHub repo: the included workflow builds the jar for you (Actions -> artifacts).

Install: drop the jar from `build/libs/` (not the `-sources` one) into `mods/` with Fabric Loader >= 0.19.3 and Fabric API.

## Notes
* Still depends on the `duchessentials` mod, same as the original (it throws on startup if missing).
  To drop that requirement: remove `"duchessentials": "*"` from fabric.mod.json and the check in PlayerHitboxFix.java.
