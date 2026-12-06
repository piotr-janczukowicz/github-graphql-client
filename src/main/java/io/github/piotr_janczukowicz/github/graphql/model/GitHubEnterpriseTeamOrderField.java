package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseTeamOrderField {
    CREATED_AT("CREATED_AT"),
    ID("ID"),
    NAME("NAME");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseTeamOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubEnterpriseTeamOrderField.class, GitHubEnterpriseTeamOrderField::value);

    private final String value;

    GitHubEnterpriseTeamOrderField(final String value) {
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
    public static GitHubEnterpriseTeamOrderField of(final String value) {
        return VALUE_INDEX.require(value, "enterprise team order field");
    }
}
