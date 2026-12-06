package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseServerUserAccountEmailOrderField {
    EMAIL("EMAIL");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseServerUserAccountEmailOrderField> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseServerUserAccountEmailOrderField.class,
                    GitHubEnterpriseServerUserAccountEmailOrderField::value);

    private final String value;

    GitHubEnterpriseServerUserAccountEmailOrderField(final String value) {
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
    public static GitHubEnterpriseServerUserAccountEmailOrderField of(final String value) {
        return VALUE_INDEX.require(value, "enterprise server user account email order field");
    }
}
