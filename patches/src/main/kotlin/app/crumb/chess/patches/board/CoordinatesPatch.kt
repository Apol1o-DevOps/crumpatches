package app.crumb.chess.patches.board

import app.morphe.patcher.patch.patch
import app.crumb.chess.patches.arrows.arrowsPatch
import app.crumb.chess.patches.misc.settings.settingsPatch
import app.crumb.chess.patches.shared.Constants
import app.crumb.chess.patches.shared.markFeaturePatched

@Suppress("unused")
val coordinatesPatch = patch(
    name = "All-square coordinates",
    description = "Adds an All-square coordinates toggle in CrumPatches and the Quick Menu " +
        "that shows subtle a1–h8 notation on every square of the board.",
) {
    compatibleWith(Constants.COMPATIBILITY)

    dependsOn(settingsPatch, arrowsPatch)

    execute {
        markFeaturePatched("coordinatesPatched")
    }
}
