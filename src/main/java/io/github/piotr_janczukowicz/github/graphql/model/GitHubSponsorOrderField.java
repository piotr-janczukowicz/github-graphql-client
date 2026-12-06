package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorOrderField {
    LOGIN("LOGIN"),
    RELEVANCE("RELEVANCE");

    private static final EnumUtils.ValueIndex<GitHubSponsorOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubSponsorOrderField.class, GitHubSponsorOrderField::value);

    private final String value;

    GitHubSponsorOrderField(final String value) {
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
    public static GitHubSponsorOrderField of(final String value) {
        return VALUE_INDEX.require(value, "sponsor order field");
    }
}
