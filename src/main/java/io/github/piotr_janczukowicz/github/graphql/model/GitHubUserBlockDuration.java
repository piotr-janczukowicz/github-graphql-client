package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubUserBlockDuration {
    ONE_DAY("ONE_DAY"),
    ONE_MONTH("ONE_MONTH"),
    ONE_WEEK("ONE_WEEK"),
    PERMANENT("PERMANENT"),
    THREE_DAYS("THREE_DAYS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubUserBlockDuration> VALUE_INDEX =
            EnumUtils.index(GitHubUserBlockDuration.class, GitHubUserBlockDuration::value);

    private final String value;

    GitHubUserBlockDuration(final String value) {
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
    public static GitHubUserBlockDuration of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
