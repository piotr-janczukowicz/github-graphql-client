package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum EnterpriseTeamOrganizationOrderField {
    CREATED_AT("CREATED_AT"),
    ID("ID"),
    LOGIN("LOGIN");

    private static final EnumUtils.ValueIndex<EnterpriseTeamOrganizationOrderField> VALUE_INDEX =
            EnumUtils.index(EnterpriseTeamOrganizationOrderField.class, EnterpriseTeamOrganizationOrderField::value);

    private final String value;

    EnterpriseTeamOrganizationOrderField(final String value) {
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
    public static EnterpriseTeamOrganizationOrderField of(final String value) {
        return VALUE_INDEX.require(value, "enterprise team organization order field");
    }
}
