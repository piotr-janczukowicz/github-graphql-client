package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum OrganizationMemberRole {
    ADMIN("ADMIN"),
    MEMBER("MEMBER");

    private static final EnumUtils.ValueIndex<OrganizationMemberRole> VALUE_INDEX =
            EnumUtils.index(OrganizationMemberRole.class, OrganizationMemberRole::value);

    private final String value;

    OrganizationMemberRole(final String value) {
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
    public static OrganizationMemberRole of(final String value) {
        return VALUE_INDEX.require(value, "organization member role");
    }
}
