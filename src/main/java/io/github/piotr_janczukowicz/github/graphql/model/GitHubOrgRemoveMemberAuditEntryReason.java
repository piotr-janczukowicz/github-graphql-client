package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrgRemoveMemberAuditEntryReason {
    SAML_EXTERNAL_IDENTITY_MISSING("SAML_EXTERNAL_IDENTITY_MISSING"),
    SAML_SSO_ENFORCEMENT_REQUIRES_EXTERNAL_IDENTITY("SAML_SSO_ENFORCEMENT_REQUIRES_EXTERNAL_IDENTITY"),
    TWO_FACTOR_ACCOUNT_RECOVERY("TWO_FACTOR_ACCOUNT_RECOVERY"),
    TWO_FACTOR_REQUIREMENT_NON_COMPLIANCE("TWO_FACTOR_REQUIREMENT_NON_COMPLIANCE"),
    USER_ACCOUNT_DELETED("USER_ACCOUNT_DELETED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrgRemoveMemberAuditEntryReason> VALUE_INDEX =
            EnumUtils.index(GitHubOrgRemoveMemberAuditEntryReason.class, GitHubOrgRemoveMemberAuditEntryReason::value);

    private final String value;

    GitHubOrgRemoveMemberAuditEntryReason(final String value) {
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
    public static GitHubOrgRemoveMemberAuditEntryReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
