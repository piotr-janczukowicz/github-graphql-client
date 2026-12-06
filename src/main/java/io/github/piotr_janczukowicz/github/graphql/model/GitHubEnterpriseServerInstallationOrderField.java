package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseServerInstallationOrderField {
    CREATED_AT("CREATED_AT"),
    CUSTOMER_NAME("CUSTOMER_NAME"),
    HOST_NAME("HOST_NAME");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseServerInstallationOrderField> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseServerInstallationOrderField.class,
                    GitHubEnterpriseServerInstallationOrderField::value);

    private final String value;

    GitHubEnterpriseServerInstallationOrderField(final String value) {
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
    public static GitHubEnterpriseServerInstallationOrderField of(final String value) {
        return VALUE_INDEX.require(value, "enterprise server installation order field");
    }
}
