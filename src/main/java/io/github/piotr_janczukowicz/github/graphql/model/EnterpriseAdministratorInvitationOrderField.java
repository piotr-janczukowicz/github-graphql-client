package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum EnterpriseAdministratorInvitationOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<EnterpriseAdministratorInvitationOrderField> VALUE_INDEX =
            EnumUtils.index(
                    EnterpriseAdministratorInvitationOrderField.class,
                    EnterpriseAdministratorInvitationOrderField::value);

    private final String value;

    EnterpriseAdministratorInvitationOrderField(final String value) {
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
    public static EnterpriseAdministratorInvitationOrderField of(final String value) {
        return VALUE_INDEX.require(value, "enterprise administrator invitation order field");
    }
}
