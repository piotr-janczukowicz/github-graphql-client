package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCollaboratorAffiliation {
    ALL("ALL"),
    DIRECT("DIRECT"),
    OUTSIDE("OUTSIDE");

    private static final EnumUtils.ValueIndex<GitHubCollaboratorAffiliation> VALUE_INDEX =
            EnumUtils.index(GitHubCollaboratorAffiliation.class, GitHubCollaboratorAffiliation::value);

    private final String value;

    GitHubCollaboratorAffiliation(final String value) {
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
    public static GitHubCollaboratorAffiliation of(final String value) {
        return VALUE_INDEX.require(value, "collaborator affiliation");
    }
}
