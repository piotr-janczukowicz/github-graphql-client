package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrgCreateAuditEntryBillingPlan {
    BUSINESS("BUSINESS"),
    BUSINESS_PLUS("BUSINESS_PLUS"),
    FREE("FREE"),
    TIERED_PER_SEAT("TIERED_PER_SEAT"),
    UNLIMITED("UNLIMITED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrgCreateAuditEntryBillingPlan> VALUE_INDEX =
            EnumUtils.index(GitHubOrgCreateAuditEntryBillingPlan.class, GitHubOrgCreateAuditEntryBillingPlan::value);

    private final String value;

    GitHubOrgCreateAuditEntryBillingPlan(final String value) {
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
    public static GitHubOrgCreateAuditEntryBillingPlan of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
