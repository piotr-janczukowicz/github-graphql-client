package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseServerUserAccountOrderField {
    LOGIN("LOGIN"),
    REMOTE_CREATED_AT("REMOTE_CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseServerUserAccountOrderField> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseServerUserAccountOrderField.class,
                    GitHubEnterpriseServerUserAccountOrderField::value);

    private final String value;

    GitHubEnterpriseServerUserAccountOrderField(final String value) {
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
    public static GitHubEnterpriseServerUserAccountOrderField of(final String value) {
        return VALUE_INDEX.require(value, "enterprise server user account order field");
    }
}
