package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorAndLifetimeValueOrderField {
    LIFETIME_VALUE("LIFETIME_VALUE"),
    SPONSOR_LOGIN("SPONSOR_LOGIN"),
    SPONSOR_RELEVANCE("SPONSOR_RELEVANCE");

    private static final EnumUtils.ValueIndex<GitHubSponsorAndLifetimeValueOrderField> VALUE_INDEX = EnumUtils.index(
            GitHubSponsorAndLifetimeValueOrderField.class, GitHubSponsorAndLifetimeValueOrderField::value);

    private final String value;

    GitHubSponsorAndLifetimeValueOrderField(final String value) {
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
    public static GitHubSponsorAndLifetimeValueOrderField of(final String value) {
        return VALUE_INDEX.require(value, "sponsor and lifetime value order field");
    }
}
