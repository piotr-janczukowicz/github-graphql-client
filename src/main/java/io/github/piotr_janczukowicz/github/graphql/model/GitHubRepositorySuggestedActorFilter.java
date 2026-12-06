package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositorySuggestedActorFilter {
    CAN_BE_ASSIGNED("CAN_BE_ASSIGNED"),
    CAN_BE_AUTHOR("CAN_BE_AUTHOR");

    private static final EnumUtils.ValueIndex<GitHubRepositorySuggestedActorFilter> VALUE_INDEX =
            EnumUtils.index(GitHubRepositorySuggestedActorFilter.class, GitHubRepositorySuggestedActorFilter::value);

    private final String value;

    GitHubRepositorySuggestedActorFilter(final String value) {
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
    public static GitHubRepositorySuggestedActorFilter of(final String value) {
        return VALUE_INDEX.require(value, "repository suggested actor filter");
    }
}
