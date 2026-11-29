package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum OrganizationCopilotCodeReviewEffortSetting {
    ADAPTIVE("ADAPTIVE"),
    BALANCED("BALANCED"),
    INHERIT("INHERIT"),
    LITE("LITE"),
    MAX("MAX");

    private static final EnumUtils.ValueIndex<OrganizationCopilotCodeReviewEffortSetting> VALUE_INDEX = EnumUtils.index(
            OrganizationCopilotCodeReviewEffortSetting.class, OrganizationCopilotCodeReviewEffortSetting::value);

    private final String value;

    OrganizationCopilotCodeReviewEffortSetting(final String value) {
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
    public static OrganizationCopilotCodeReviewEffortSetting of(final String value) {
        return VALUE_INDEX.require(value, "organization copilot code review effort setting");
    }
}
