# Minecraft-Server-Core

2016/2017 Minecraft server core plugin for shared network commands, player utilities, and backend helpers. This project acts as a reusable foundation for multiple Minecraft servers rather than a single minigame.

## What It Does

- Registers common network commands such as teleporting, healing, gamemode switching, lobby/hub routing, inventory viewing, clearing chat, and kicking players.
- Provides staff and moderation tools including silent join, player info, disguise helpers, and inventory management.
- Includes shared API utilities for MySQL access, player logging, reflection, skins, time, and disguise behavior.
- Centralizes frequently reused server features so game-mode plugins can stay focused on gameplay.

## Repository Layout

- `src/main/java/dev/tjxjnoobie/API/` - shared server APIs and utility classes.
- `src/main/java/dev/tjxjnoobie/Commands/` - command implementations.
- `src/main/java/dev/tjxjnoobie/Events/` - player/server event listeners.
- `plugin.yml` - Bukkit plugin metadata and command registrations.
- `pom.xml` - Maven build configuration.

## Tech Stack

- Java
- Bukkit/Spigot API
- Maven
- MySQL utility code

## Status

Archived network-core project from the 2016/2017 era. It documents an early shared-server foundation for Minecraft network development.
