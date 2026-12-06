package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseUserAccountMembershipRole {
    MEMBER("MEMBER"),
    OWNER("OWNER"),
    UNAFFILIATED("UNAFFILIATED");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseUserAccountMembershipRole> VALUE_INDEX = EnumUtils.index(
            GitHubEnterpriseUserAccountMembershipRole.class, GitHubEnterpriseUserAccountMembershipRole::value);

    private final String value;

    GitHubEnterpriseUserAccountMembershipRole(final String value) {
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
    public static GitHubEnterpriseUserAccountMembershipRole of(final String value) {
        return VALUE_INDEX.require(value, "enterprise user account membership role");
    }
}
