package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum CopilotCodeReviewEffortLevel {
    ADAPTIVE("ADAPTIVE"),
    BALANCED("BALANCED"),
    LITE("LITE"),
    MAX("MAX"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<CopilotCodeReviewEffortLevel> VALUE_INDEX =
            EnumUtils.index(CopilotCodeReviewEffortLevel.class, CopilotCodeReviewEffortLevel::value);

    private final String value;

    CopilotCodeReviewEffortLevel(final String value) {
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
    public static CopilotCodeReviewEffortLevel of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
