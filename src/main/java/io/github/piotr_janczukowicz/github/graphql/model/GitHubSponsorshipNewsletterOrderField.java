package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorshipNewsletterOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubSponsorshipNewsletterOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubSponsorshipNewsletterOrderField.class, GitHubSponsorshipNewsletterOrderField::value);

    private final String value;

    GitHubSponsorshipNewsletterOrderField(final String value) {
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
    public static GitHubSponsorshipNewsletterOrderField of(final String value) {
        return VALUE_INDEX.require(value, "sponsorship newsletter order field");
    }
}
