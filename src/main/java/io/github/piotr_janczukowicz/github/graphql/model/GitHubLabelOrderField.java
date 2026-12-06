package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubLabelOrderField {
    CREATED_AT("CREATED_AT"),
    ISSUE_COUNT("ISSUE_COUNT"),
    NAME("NAME");

    private static final EnumUtils.ValueIndex<GitHubLabelOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubLabelOrderField.class, GitHubLabelOrderField::value);

    private final String value;

    GitHubLabelOrderField(final String value) {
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
    public static GitHubLabelOrderField of(final String value) {
        return VALUE_INDEX.require(value, "label order field");
    }
}
