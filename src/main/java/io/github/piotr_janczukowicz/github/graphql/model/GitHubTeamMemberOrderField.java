package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTeamMemberOrderField {
    CREATED_AT("CREATED_AT"),
    LOGIN("LOGIN");

    private static final EnumUtils.ValueIndex<GitHubTeamMemberOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubTeamMemberOrderField.class, GitHubTeamMemberOrderField::value);

    private final String value;

    GitHubTeamMemberOrderField(final String value) {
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
    public static GitHubTeamMemberOrderField of(final String value) {
        return VALUE_INDEX.require(value, "team member order field");
    }
}
