package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSecurityAdvisoryOrderField {
    EPSS_PERCENTAGE("EPSS_PERCENTAGE"),
    EPSS_PERCENTILE("EPSS_PERCENTILE"),
    PUBLISHED_AT("PUBLISHED_AT"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GitHubSecurityAdvisoryOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubSecurityAdvisoryOrderField.class, GitHubSecurityAdvisoryOrderField::value);

    private final String value;

    GitHubSecurityAdvisoryOrderField(final String value) {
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
    public static GitHubSecurityAdvisoryOrderField of(final String value) {
        return VALUE_INDEX.require(value, "security advisory order field");
    }
}
