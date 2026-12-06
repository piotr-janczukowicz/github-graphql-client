package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorsTierOrderField {
    CREATED_AT("CREATED_AT"),
    MONTHLY_PRICE_IN_CENTS("MONTHLY_PRICE_IN_CENTS");

    private static final EnumUtils.ValueIndex<GitHubSponsorsTierOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubSponsorsTierOrderField.class, GitHubSponsorsTierOrderField::value);

    private final String value;

    GitHubSponsorsTierOrderField(final String value) {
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
    public static GitHubSponsorsTierOrderField of(final String value) {
        return VALUE_INDEX.require(value, "sponsors tier order field");
    }
}
