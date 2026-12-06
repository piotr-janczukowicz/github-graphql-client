package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTeamOrderField {
    NAME("NAME");

    private static final EnumUtils.ValueIndex<GitHubTeamOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubTeamOrderField.class, GitHubTeamOrderField::value);

    private final String value;

    GitHubTeamOrderField(final String value) {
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
    public static GitHubTeamOrderField of(final String value) {
        return VALUE_INDEX.require(value, "team order field");
    }
}
