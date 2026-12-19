# Shoulder Surfing Reloaded: Camera Fixes & Additions

![Showcase](assets/showcase.gif)

Fixes Shoulder Surfing Reloaded for other mods: guns and spells hit the crosshair, Epic Fight and Better Lockon lock-on stop fighting the camera, and riding on ships keeps the shoulder view. Client-side only.

Full feature list on [CurseForge](https://www.curseforge.com/minecraft/mc-mods/shoulder-surfing-reloaded-camera-fixes-additions).

## Download

[CurseForge](https://www.curseforge.com/minecraft/mc-mods/shoulder-surfing-reloaded-camera-fixes-additions) or [GitHub releases](https://github.com/Seramicx/ssr-camera-fixes/releases). Needs Shoulder Surfing Reloaded 5.0+ (4.17+ on 1.19.2). Fabric also needs Fabric API and Forge Config API Port.

| Folder | Loader | Minecraft | Java |
|---|---|---|---|
| `forge` | Forge | 1.20.1 | 17 |
| `forge-1.19.2` | Forge | 1.19.2 | 17 |
| `neoforge` | NeoForge | 1.21.1 | 21 |
| `fabric` | Fabric | 1.20.1 | 17 |
| `fabric-1211` | Fabric | 1.21.1 | 21 |

`common` holds code shared by `forge`, `forge-1.19.2` and `fabric`. `neoforge` and `fabric-1211` keep their own copies.

## Items and keys from other mods

SSR already turns you to the crosshair for vanilla right-click items. Many modded guns and wands fire from a keybind or send their own packet, so the shot leaves in the direction your body faced instead of where the crosshair is. This mod turns you to the crosshair right before those are sent, for any mod, without needing a specific integration:

- Right-click items that aren't blocks or food (`aimAllItems`, on by default)
- Items you list in `aimItems`, or items that shoot on left click in `aimOnAttackItems`
- Keybinds you list in `aimKeys`, such as a spell or ability key

If something from another mod still fires the wrong way, add it in game. Hold the item and type:

- `/ssrfix aim` - turn to the crosshair when you use it
- `/ssrfix aim attack` - same, for items that shoot on left click
- `/ssrfix ignore` - never turn for this item

Put `mod` on the end (`/ssrfix aim mod`) to cover every item from that mod. For a key, type `/ssrfix aimkey` (spells, abilities) or `/ssrfix dashkey` (dash, roll, dodge) and press it. You can also type the key after the command: Tab suggests keybinds and matches the names shown in Controls, which also works for keys that aren't bound yet. `/ssrfix list` shows what you've added (click an entry to remove it), and `/ssrfix remove` takes the held item off every list. Changes are saved to the config and work straight away.

On NeoForge and Fabric 1.21.1 these settings are also in a config screen (the Mods button on NeoForge, Mod Menu on Fabric).

In `config/ssrcamerafixes-client.toml`, keys use their name from `options.txt` without the `key_` prefix, and a trailing `*` matches every key starting with that text. Entries can be an item id (`goety:soul_staff`), a whole mod (`goety:*`) or an item tag (`#forge:tools`). `ignoredItems` turns aiming off for an item or mod; TaCZ and Superb Warfare are in it by default because their integrations handle aiming.

A data pack can do the same with the item tags `ssrcamerafixes:aim_at_crosshair`, `ssrcamerafixes:aim_at_crosshair_on_attack` and `ssrcamerafixes:never_aim`. Tags come from the server, so on a multiplayer server the data pack has to be installed there; the config lists work on any server.

Aiming follows SSR's "turn player when using item" setting unless you change `turnOnUse`. It is skipped during free look and during Epic Fight lock-on, where Epic Fight turns you toward the locked target.

Dash, roll and dodge keys from other mods launch you the way your body faces, which in shoulder surfing is often not where you are looking. Add those keys with `/ssrfix dashkey` (or put them in `faceCameraKeys`) and your character turns to the camera direction before the key fires.

## Config

`config/ssrcamerafixes-client.toml`:

- `cameraOverheadOffsetY` - overhead height (default `1.2`). X locked to 0 in overhead; Z comes from SSR's `offset_z`.
- `disableFollowPlayerRotations` - turns off SSR idle camera follow.
- `decoupleHeldCrossbow` - keeps the camera decoupled while a loaded crossbow is held (default `false`, SSR's stock coupling).
- `turnOnAttack`, `turnOnUse` - `FOLLOW_SSR` (default) uses SSR's "turn player when attacking" and "turn player when using item" settings. `ALWAYS` and `NEVER` override them for this mod's turning.
- `aimAllItems`, `aimItems`, `aimOnAttackItems`, `ignoredItems`, `aimKeys`, `faceCameraKeys` - see [Items and keys from other mods](#items-and-keys-from-other-mods).
- `attackBodySnap` - body and head follow the swing when you attack.
- `aimingBodyFollow` - body follows the crosshair while drawing a bow, casting, eating or blocking.
- `restoreShoulderSurfing` - switches back to shoulder surfing when another mod drops you into plain third person without you pressing a perspective key (default `false`). Leave it off if a mod uses plain third person on purpose for its own camera.
- `[compat]` - one switch per supported mod (`epicfight`, `tacz`, `cgm`, ...). Setting one to `false` makes this mod leave that mod alone. Restart the game after changing these.

Other offsets live in `config/shouldersurfing-client.toml`.

## Keybinds

- Shoulder Cycle - default `O`. Right shoulder -> left shoulder -> overhead -> right.

The side is not saved. It starts each session on whichever shoulder SSR's own `offset_x` points at, so you can edit `shouldersurfing-client.toml` while the game is running without this mod overwriting it.

TaCZ defaults its "Interact With Gun" key to `O` too, and that key opens the gun smith table. Rebind one of them in Controls if you run both.

## Building

```
./gradlew :forge:build
```

Swap in any folder name from the table. The jar ends up in that folder's `build/libs/`.

## Issues

Report bugs on the [issue tracker](https://github.com/Seramicx/ssr-camera-fixes/issues). Include your loader, Minecraft version, this mod's version and the log.

## License

MIT
