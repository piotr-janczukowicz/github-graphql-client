package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectColumnPurpose {
    DONE("DONE"),
    IN_PROGRESS("IN_PROGRESS"),
    TODO("TODO"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectColumnPurpose> VALUE_INDEX =
            EnumUtils.index(GitHubProjectColumnPurpose.class, GitHubProjectColumnPurpose::value);

    private final String value;

    GitHubProjectColumnPurpose(final String value) {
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
    public static GitHubProjectColumnPurpose of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
