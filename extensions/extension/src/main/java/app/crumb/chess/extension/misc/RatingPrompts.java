package app.crumb.chess.extension.misc;

import app.crumb.chess.extension.Features;

public final class RatingPrompts {
    private RatingPrompts() {}

    /** False while No rating prompts is on: the app then never decides to ask. */
    public static boolean allowed() {
        return !(Features.noRatingPromptsPatched() && Features.isEnabled(Features.NO_RATING_PROMPTS));
    }
}
