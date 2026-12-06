package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryInteractionLimitOrigin {
    ORGANIZATION("ORGANIZATION"),
    REPOSITORY("REPOSITORY"),
    USER("USER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryInteractionLimitOrigin> VALUE_INDEX = EnumUtils.index(
            GitHubRepositoryInteractionLimitOrigin.class, GitHubRepositoryInteractionLimitOrigin::value);

    private final String value;

    GitHubRepositoryInteractionLimitOrigin(final String value) {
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
    public static GitHubRepositoryInteractionLimitOrigin of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
