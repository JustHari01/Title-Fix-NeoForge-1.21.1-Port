# Title Fix (UNOFFICIAL)

Unofficial NeoForge adaptation of Title Fix by DuncanRuns (MIT). Original exact Fabric release: https://modrinth.com/mod/title-fix-mod/version/LR1jneCC . Exact MIT source: https://github.com/DuncanRuns/Title-Fix-Mod/tree/bdf9b6fc5a35bfde3f0dcb3caf6da73752f16731 . Original license and credit included. This is not an upstream release.

Keeps the original clearing of the old title/subtitle and restores vanilla title fade timings on client-world teardown. Newly clears the outgoing world's actionbar text and any time it had left, so the previous world's HUD status cannot appear on entering another world. Normal actionbars in the current session, ordinary /title clear, and new titles from the new world are intentionally unaffected. No server changes, extra downloads, network interception or copied artwork.

Alpha: Minecraft 1.21.1, NeoForge 21.1.268, Java 21, client only. Verified two actual isolated native integrated worlds and ordinary title/subtitle/actionbar commands, including an old actionbar still active at native shutdown, the same-world title-clear control, the next world presenting its own HUD, actual frame captures, and both worlds saved. Dedicated multiplayer, proxy reconfiguration and other mods are not verified.

## AI assistance

AI tools assisted with the compatibility port and release documentation.
