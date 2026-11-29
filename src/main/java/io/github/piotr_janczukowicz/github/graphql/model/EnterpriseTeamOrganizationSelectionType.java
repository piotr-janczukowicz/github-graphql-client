package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum EnterpriseTeamOrganizationSelectionType {
    ALL("ALL"),
    DISABLED("DISABLED"),
    SELECTED("SELECTED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<EnterpriseTeamOrganizationSelectionType> VALUE_INDEX = EnumUtils.index(
            EnterpriseTeamOrganizationSelectionType.class, EnterpriseTeamOrganizationSelectionType::value);

    private final String value;

    EnterpriseTeamOrganizationSelectionType(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static EnterpriseTeamOrganizationSelectionType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
