package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum EnterpriseUserAccountMembershipRole {
    MEMBER("MEMBER"),
    OWNER("OWNER"),
    UNAFFILIATED("UNAFFILIATED");

    private static final EnumUtils.ValueIndex<EnterpriseUserAccountMembershipRole> VALUE_INDEX =
            EnumUtils.index(EnterpriseUserAccountMembershipRole.class, EnterpriseUserAccountMembershipRole::value);

    private final String value;

    EnterpriseUserAccountMembershipRole(final String value) {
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
    public static EnterpriseUserAccountMembershipRole of(final String value) {
        return VALUE_INDEX.require(value, "enterprise user account membership role");
    }
}
