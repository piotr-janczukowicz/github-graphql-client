package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum OrgCreateAuditEntryBillingPlan {
    BUSINESS("BUSINESS"),
    BUSINESS_PLUS("BUSINESS_PLUS"),
    FREE("FREE"),
    TIERED_PER_SEAT("TIERED_PER_SEAT"),
    UNLIMITED("UNLIMITED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<OrgCreateAuditEntryBillingPlan> VALUE_INDEX =
            EnumUtils.index(OrgCreateAuditEntryBillingPlan.class, OrgCreateAuditEntryBillingPlan::value);

    private final String value;

    OrgCreateAuditEntryBillingPlan(final String value) {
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
    public static OrgCreateAuditEntryBillingPlan of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
