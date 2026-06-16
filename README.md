# SlimefunServerEssentials

> ### 🔧 Rework
> This is a community **rework / fork** of [**SlimefunServerEssentials**](https://github.com/JustAHuman-xD/SlimefunServerEssentials) by **JustAHuman-xD**, updated for **Minecraft 1.21.4 (Paper)**.
> All credit for the original plugin goes to the original author — this fork only updates and reworks it. Licensed under MIT (see [LICENSE](LICENSE)).

A Paper/Spigot plugin that exports Slimefun4 items & recipes to `.json` files and pushes them to clients running the **SMI (Slime Meta Item)** / SlimefunEssentials mod, so the items and recipes show up in the client's recipe viewer.

### Requirements
- Paper/Spigot **1.21.4**
- **Slimefun4** — built against the [SlimefunGuguProject fork](https://github.com/SlimefunGuguProject/Slimefun4)

### Building
Maven project (Java 21):
```
mvn clean package
```
The Slimefun4 dependency is wired as a local `system`-scoped jar under `libs/` so it compiles against the exact server build (reflection field names match at runtime). For CI / other machines, swap the dependency in `pom.xml` to the fork's maven coords:
`com.github.SlimefunGuguProject:Slimefun4` from `https://maven.norain.city/`.

Output: `target/SlimefunServerEssentials-0.3.0.jar` → drop into the server's `plugins/` folder alongside Slimefun4.

### Original project
- Plugin: <https://github.com/JustAHuman-xD/SlimefunServerEssentials>
- Companion mod: <https://github.com/JustAHuman-xD/SlimefunEssentials>
