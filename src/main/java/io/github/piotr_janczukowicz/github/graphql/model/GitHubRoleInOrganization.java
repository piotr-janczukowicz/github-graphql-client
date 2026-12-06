package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRoleInOrganization {
    DIRECT_MEMBER("DIRECT_MEMBER"),
    OWNER("OWNER"),
    UNAFFILIATED("UNAFFILIATED");

    private static final EnumUtils.ValueIndex<GitHubRoleInOrganization> VALUE_INDEX =
            EnumUtils.index(GitHubRoleInOrganization.class, GitHubRoleInOrganization::value);

    private final String value;

    GitHubRoleInOrganization(final String value) {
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
    public static GitHubRoleInOrganization of(final String value) {
        return VALUE_INDEX.require(value, "role in organization");
    }
}
