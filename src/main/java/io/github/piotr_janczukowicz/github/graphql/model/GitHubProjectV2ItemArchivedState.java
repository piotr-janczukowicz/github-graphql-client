package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2ItemArchivedState {
    ARCHIVED("ARCHIVED"),
    NOT_ARCHIVED("NOT_ARCHIVED");

    private static final EnumUtils.ValueIndex<GitHubProjectV2ItemArchivedState> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2ItemArchivedState.class, GitHubProjectV2ItemArchivedState::value);

    private final String value;

    GitHubProjectV2ItemArchivedState(final String value) {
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
    public static GitHubProjectV2ItemArchivedState of(final String value) {
        return VALUE_INDEX.require(value, "project v2 item archived state");
    }
}
