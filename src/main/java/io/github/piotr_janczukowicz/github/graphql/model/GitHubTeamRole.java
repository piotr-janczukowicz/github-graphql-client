package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTeamRole {
    ADMIN("ADMIN"),
    MEMBER("MEMBER");

    private static final EnumUtils.ValueIndex<GitHubTeamRole> VALUE_INDEX =
            EnumUtils.index(GitHubTeamRole.class, GitHubTeamRole::value);

    private final String value;

    GitHubTeamRole(final String value) {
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
    public static GitHubTeamRole of(final String value) {
        return VALUE_INDEX.require(value, "team role");
    }
}
