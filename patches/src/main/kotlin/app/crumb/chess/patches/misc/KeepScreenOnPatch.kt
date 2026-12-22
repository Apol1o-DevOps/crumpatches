package app.crumb.chess.patches.misc

import app.morphe.patcher.patch.patch
import app.crumb.chess.patches.misc.settings.settingsPatch
import app.crumb.chess.patches.shared.Constants
import app.crumb.chess.patches.shared.markFeaturePatched

@Suppress("unused")
val keepScreenOnPatch = patch(
    name = "Keep screen on",
    description = "Keeps the screen awake whenever Chess.com is open. Switch it in CrumPatches.",
) {
    compatibleWith(Constants.COMPATIBILITY)

    dependsOn(settingsPatch)

    execute {
        markFeaturePatched("keepScreenOnPatched")
    }
}
