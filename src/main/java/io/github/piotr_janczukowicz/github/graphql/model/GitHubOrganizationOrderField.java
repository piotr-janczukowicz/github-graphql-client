package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationOrderField {
    CREATED_AT("CREATED_AT"),
    LOGIN("LOGIN");

    private static final EnumUtils.ValueIndex<GitHubOrganizationOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubOrganizationOrderField.class, GitHubOrganizationOrderField::value);

    private final String value;

    GitHubOrganizationOrderField(final String value) {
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
    public static GitHubOrganizationOrderField of(final String value) {
        return VALUE_INDEX.require(value, "organization order field");
    }
}
