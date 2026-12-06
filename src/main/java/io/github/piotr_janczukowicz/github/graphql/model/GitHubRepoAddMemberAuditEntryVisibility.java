package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepoAddMemberAuditEntryVisibility {
    INTERNAL("INTERNAL"),
    PRIVATE("PRIVATE"),
    PUBLIC("PUBLIC"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepoAddMemberAuditEntryVisibility> VALUE_INDEX = EnumUtils.index(
            GitHubRepoAddMemberAuditEntryVisibility.class, GitHubRepoAddMemberAuditEntryVisibility::value);

    private final String value;

    GitHubRepoAddMemberAuditEntryVisibility(final String value) {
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
    public static GitHubRepoAddMemberAuditEntryVisibility of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
