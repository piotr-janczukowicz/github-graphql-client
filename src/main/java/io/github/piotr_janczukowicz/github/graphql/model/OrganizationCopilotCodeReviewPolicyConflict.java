package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum OrganizationCopilotCodeReviewPolicyConflict {
    POLICY_MANAGED_BY_ENTERPRISE("POLICY_MANAGED_BY_ENTERPRISE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<OrganizationCopilotCodeReviewPolicyConflict> VALUE_INDEX =
            EnumUtils.index(
                    OrganizationCopilotCodeReviewPolicyConflict.class,
                    OrganizationCopilotCodeReviewPolicyConflict::value);

    private final String value;

    OrganizationCopilotCodeReviewPolicyConflict(final String value) {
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
    public static OrganizationCopilotCodeReviewPolicyConflict of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
