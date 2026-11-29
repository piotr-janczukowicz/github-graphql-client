package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum EnterpriseMembershipType {
    ADMIN("ADMIN"),
    ALL("ALL"),
    BILLING_MANAGER("BILLING_MANAGER"),
    ORG_MEMBERSHIP("ORG_MEMBERSHIP");

    private static final EnumUtils.ValueIndex<EnterpriseMembershipType> VALUE_INDEX =
            EnumUtils.index(EnterpriseMembershipType.class, EnterpriseMembershipType::value);

    private final String value;

    EnterpriseMembershipType(final String value) {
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
    public static EnterpriseMembershipType of(final String value) {
        return VALUE_INDEX.require(value, "enterprise membership type");
    }
}
