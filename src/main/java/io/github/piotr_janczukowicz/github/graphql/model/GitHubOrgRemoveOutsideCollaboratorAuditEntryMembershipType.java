package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType {
    BILLING_MANAGER("BILLING_MANAGER"),
    OUTSIDE_COLLABORATOR("OUTSIDE_COLLABORATOR"),
    UNAFFILIATED("UNAFFILIATED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType.class,
                    GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType::value);

    private final String value;

    GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType(final String value) {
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
    public static GitHubOrgRemoveOutsideCollaboratorAuditEntryMembershipType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
