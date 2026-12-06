package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTeamMemberRole {
    MAINTAINER("MAINTAINER"),
    MEMBER("MEMBER");

    private static final EnumUtils.ValueIndex<GitHubTeamMemberRole> VALUE_INDEX =
            EnumUtils.index(GitHubTeamMemberRole.class, GitHubTeamMemberRole::value);

    private final String value;

    GitHubTeamMemberRole(final String value) {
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
    public static GitHubTeamMemberRole of(final String value) {
        return VALUE_INDEX.require(value, "team member role");
    }
}
