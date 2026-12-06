package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPinnedDiscussionGradient {
    BLUE_MINT("BLUE_MINT"),
    BLUE_PURPLE("BLUE_PURPLE"),
    PINK_BLUE("PINK_BLUE"),
    PURPLE_CORAL("PURPLE_CORAL"),
    RED_ORANGE("RED_ORANGE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubPinnedDiscussionGradient> VALUE_INDEX =
            EnumUtils.index(GitHubPinnedDiscussionGradient.class, GitHubPinnedDiscussionGradient::value);

    private final String value;

    GitHubPinnedDiscussionGradient(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubPinnedDiscussionGradient of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
