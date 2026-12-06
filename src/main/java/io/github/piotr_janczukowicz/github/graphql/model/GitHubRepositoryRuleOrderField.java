package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRuleOrderField {
    CREATED_AT("CREATED_AT"),
    TYPE("TYPE"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRuleOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryRuleOrderField.class, GitHubRepositoryRuleOrderField::value);

    private final String value;

    GitHubRepositoryRuleOrderField(final String value) {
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
    public static GitHubRepositoryRuleOrderField of(final String value) {
        return VALUE_INDEX.require(value, "repository rule order field");
    }
}
