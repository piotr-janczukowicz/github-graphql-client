package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility {
    ALL("ALL"),
    INTERNAL("INTERNAL"),
    NONE("NONE"),
    PRIVATE("PRIVATE"),
    PRIVATE_INTERNAL("PRIVATE_INTERNAL"),
    PUBLIC("PUBLIC"),
    PUBLIC_INTERNAL("PUBLIC_INTERNAL"),
    PUBLIC_PRIVATE("PUBLIC_PRIVATE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility>
            VALUE_INDEX = EnumUtils.index(
                    GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility.class,
                    GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility::value);

    private final String value;

    GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility(final String value) {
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
    public static GitHubOrgUpdateMemberRepositoryCreationPermissionAuditEntryVisibility of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
