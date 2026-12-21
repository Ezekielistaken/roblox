# Avatar Menu (Fabric, Minecraft 1.21.11)

Press **Right Shift** to open the menu (rebindable in Controls).

- **Korblox** - your right leg becomes an armored skeletal leg with glowing cracks and a gem.
- **Headless** - your head (and hat layer/helmet) disappears and original steampunk horns appear:
  brass crown, curved midnight-steel horns, spinning gears, pulsing glow, steam + sparkle particles (3rd person).
- **Animations** - Roblox-style wide walk swing, arms-up jump, arms-out fall, ladder climbing.

Only YOUR player is changed (client side, other players see nothing). Toggles save to `config/avatarmenu.properties`.

## Build
Needs JDK 25 to build (the mod itself runs on Java 21).  Run `./gradlew build` (Windows: `gradlew.bat build`).
The jar is `build/libs/avatarmenu-1.0.0.jar` -> put it in `mods/` with Fabric API.
Uses Mojang mappings, same as the official fabric-example-mod for 1.21.11.

The horns and Korblox leg are original designs (not Roblox assets). Textures:
`src/client/resources/assets/avatarmenu/textures/entity/` - edit freely (64x64 atlas, `_glow` = fullbright layer).
