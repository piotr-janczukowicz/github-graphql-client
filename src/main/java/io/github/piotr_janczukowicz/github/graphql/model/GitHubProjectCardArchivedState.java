package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectCardArchivedState {
    @Deprecated
    ARCHIVED("ARCHIVED"),
    @Deprecated
    NOT_ARCHIVED("NOT_ARCHIVED");

    private static final EnumUtils.ValueIndex<GitHubProjectCardArchivedState> VALUE_INDEX =
            EnumUtils.index(GitHubProjectCardArchivedState.class, GitHubProjectCardArchivedState::value);

    private final String value;

    GitHubProjectCardArchivedState(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    public static GitHubProjectCardArchivedState of(final String value) {
        return VALUE_INDEX.require(value, "project card archived state");
    }
}
