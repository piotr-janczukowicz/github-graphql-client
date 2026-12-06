package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrgUpdateMemberAuditEntryPermission {
    ADMIN("ADMIN"),
    READ("READ"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrgUpdateMemberAuditEntryPermission> VALUE_INDEX = EnumUtils.index(
            GitHubOrgUpdateMemberAuditEntryPermission.class, GitHubOrgUpdateMemberAuditEntryPermission::value);

    private final String value;

    GitHubOrgUpdateMemberAuditEntryPermission(final String value) {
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
    public static GitHubOrgUpdateMemberAuditEntryPermission of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
