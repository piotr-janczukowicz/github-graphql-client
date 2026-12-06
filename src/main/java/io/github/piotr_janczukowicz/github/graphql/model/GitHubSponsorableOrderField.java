package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorableOrderField {
    LOGIN("LOGIN");

    private static final EnumUtils.ValueIndex<GitHubSponsorableOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubSponsorableOrderField.class, GitHubSponsorableOrderField::value);

    private final String value;

    GitHubSponsorableOrderField(final String value) {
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
    public static GitHubSponsorableOrderField of(final String value) {
        return VALUE_INDEX.require(value, "sponsorable order field");
    }
}
