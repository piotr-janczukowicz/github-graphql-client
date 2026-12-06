package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrgRemoveMemberAuditEntryMembershipType {
    ADMIN("ADMIN"),
    BILLING_MANAGER("BILLING_MANAGER"),
    DIRECT_MEMBER("DIRECT_MEMBER"),
    OUTSIDE_COLLABORATOR("OUTSIDE_COLLABORATOR"),
    SUSPENDED("SUSPENDED"),
    UNAFFILIATED("UNAFFILIATED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrgRemoveMemberAuditEntryMembershipType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrgRemoveMemberAuditEntryMembershipType.class,
                    GitHubOrgRemoveMemberAuditEntryMembershipType::value);

    private final String value;

    GitHubOrgRemoveMemberAuditEntryMembershipType(final String value) {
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
    public static GitHubOrgRemoveMemberAuditEntryMembershipType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
