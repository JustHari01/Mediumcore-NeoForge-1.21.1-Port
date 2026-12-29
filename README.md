# Mediumcore (UNOFFICIAL) for NeoForge 1.21.1

A community port of [Alex's Mediumcore by Alexthe668](https://github.com/AlexModGuy/Mediumcore/tree/c999a0427033684827714dd64fe9d6e22dea35f8). The original author is independent of this port.

Choose Mediumcore when creating a world. With default settings, death reduces maximum health by one heart, down to three hearts. Eating a golden apple or enchanted golden apple restores one lost heart, up to ten. Temporary absorption hearts are separate.

## Alpha 2

Turning off mediumcoreMode removes this mod's maximum health adjustments immediately. Turning it back on restores the saved penalty. The same rule applies when joining a world. The integrated client test confirmed 18 HP after respawn, 20 while disabled, 18 on reactivation and 20 after eating a golden apple.

## Installation

Use Minecraft 1.21.1, NeoForge 21.1.259 and Java 21. Install on both sides. On a dedicated server set `mediumcore=true` in server.properties. Check the rule with `/gamerule mediumcoreMode`. Configuration lives in config/mediumcore-common.toml.

## Alpha verification

Build with Java 21 and `gradlew.bat jar`. This port updates game rule synchronization, health modifiers, HUD rendering, item tags and world creation for 1.21.1.

The packaged JAR passed dedicated server startup, reload and simulated player checks. The development client created a Mediumcore world and showed ten hearts, nine after respawn and ten plus two absorption hearts after a golden apple. A separate development client connected to a dedicated server running the Alpha 2 JAR on the same machine. The client received the rule and maximum health changes after death, respawn and both rule toggles. Internet play and simultaneous players remain untested.

[Port source](https://github.com/JustHari01/Mediumcore-NeoForge-1.21.1-Port) - GPL-3.0-only per the [original listing](https://modrinth.com/mod/alexs-mediumcore). See NOTICE.md for the upstream metadata discrepancy and changes.

AI generated substantial portions of this port's compatibility code, the rule-toggle fix, test automation and documentation. This disclosure concerns the unofficial port. The heart and logo textures come from AlexModGuy's original project.
