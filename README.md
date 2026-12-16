# AFC Compat

A standalone Minecraft addon that lets you use Create Fire Control from a Synaxis control chair while keeping Aviation mouse flight and Input Capture enabled.

**Players** • Open **Releases** on the right of the GitHub repository and download `afc-compat-1.0.0.jar` from the release assets. The source archives are for developers.

## What it does

- Adds a Fire Control page to the chair bindings screen with keyboard and mouse shortcuts.
- Uses the Create wireless frequencies already assigned on the bound Fire Control computer.
- Keeps ordinary third-person camera switching available and routes mouse movement to the optical pod while the chair locks the view.
- Imports legacy V3 settings on first use. The new file is `config/afc-compat.properties`. The old file stays in place.

## Version targets

| Component | Version |
| --- | --- |
| Minecraft | 1.21.1 |
| NeoForge | 21.1.x, compiled against 21.1.268 |
| Java | 21 |
| Create | 6.0.10 |
| Aviation | 1.9.2 |
| Synaxis | 1.7.0 |
| Create Fire Control | Original 1.0.5.1 or 1.0.6beta3 |

Install each mod's own dependencies too. Fire Control 1.0.6beta3 requires `mianbaos_modernwarfare` 2.8.0beta or newer. Both FC builds were checked at build time. In-game testing was reported by the project owner. Other combinations are unverified.

## Install and configure

1. Back up your world and close Minecraft. Move any V1–V3 patched Fire Control JAR out of the mods folder.
2. Put AFC Compat and exactly one original Fire Control JAR in your mods folder alongside the dependencies. Multiplayer needs matching versions on the client and server.
3. Bind the Fire Control computer to the chair. Set a distinct Create frequency pair for each function you want to operate independently. Other receivers on the same frequency may respond too.
4. In the chair bindings, click **Fire Control**. Use the page controls to find an action. Click its input field and press a key or mouse button. Delete clears a binding during capture. Escape cancels. Changes save automatically.
5. Keep Input Capture enabled. Close the menu and check camera switching and optical pod movement.

## Troubleshooting

If a shortcut does nothing, check the chair link, Input Capture, the frequency pair and conflicting keys. The direct radar shortcut is separate from the frequency-based actions. Bindings are shared across chairs on the same client.

For bugs, open a GitHub issue with the mod versions, single-player or multiplayer, reproduction steps, and expected and actual results. Remove personal details, server addresses and credentials before posting log excerpts.

## Development

See [BUILD.md](BUILD.md). This addon relies on some internal Fire Control and Synaxis methods. New upstream versions may require changes. The current build accepts the two known action counts, 46 and 47.

This is an independent compatibility project. The original mods remain the work of their respective authors and are distributed separately. All rights reserved.
