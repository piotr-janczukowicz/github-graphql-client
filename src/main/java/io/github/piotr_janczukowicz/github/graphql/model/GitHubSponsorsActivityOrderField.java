package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorsActivityOrderField {
    TIMESTAMP("TIMESTAMP");

    private static final EnumUtils.ValueIndex<GitHubSponsorsActivityOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubSponsorsActivityOrderField.class, GitHubSponsorsActivityOrderField::value);

    private final String value;

    GitHubSponsorsActivityOrderField(final String value) {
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
    public static GitHubSponsorsActivityOrderField of(final String value) {
        return VALUE_INDEX.require(value, "sponsors activity order field");
    }
}
