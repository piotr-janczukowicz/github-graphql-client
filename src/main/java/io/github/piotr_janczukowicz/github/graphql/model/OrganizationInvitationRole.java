package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum OrganizationInvitationRole {
    ADMIN("ADMIN"),
    BILLING_MANAGER("BILLING_MANAGER"),
    DIRECT_MEMBER("DIRECT_MEMBER"),
    REINSTATE("REINSTATE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<OrganizationInvitationRole> VALUE_INDEX =
            EnumUtils.index(OrganizationInvitationRole.class, OrganizationInvitationRole::value);

    private final String value;

    OrganizationInvitationRole(final String value) {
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
    public static OrganizationInvitationRole of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
