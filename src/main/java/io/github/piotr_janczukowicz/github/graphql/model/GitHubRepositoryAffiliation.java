package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryAffiliation {
    COLLABORATOR("COLLABORATOR"),
    ORGANIZATION_MEMBER("ORGANIZATION_MEMBER"),
    OWNER("OWNER");

    private static final EnumUtils.ValueIndex<GitHubRepositoryAffiliation> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryAffiliation.class, GitHubRepositoryAffiliation::value);

    private final String value;

    GitHubRepositoryAffiliation(final String value) {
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
    public static GitHubRepositoryAffiliation of(final String value) {
        return VALUE_INDEX.require(value, "repository affiliation");
    }
}
