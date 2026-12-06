package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseMembershipType {
    ADMIN("ADMIN"),
    ALL("ALL"),
    BILLING_MANAGER("BILLING_MANAGER"),
    ORG_MEMBERSHIP("ORG_MEMBERSHIP");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseMembershipType> VALUE_INDEX =
            EnumUtils.index(GitHubEnterpriseMembershipType.class, GitHubEnterpriseMembershipType::value);

    private final String value;

    GitHubEnterpriseMembershipType(final String value) {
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
    public static GitHubEnterpriseMembershipType of(final String value) {
        return VALUE_INDEX.require(value, "enterprise membership type");
    }
}
