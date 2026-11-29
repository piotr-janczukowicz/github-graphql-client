package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum CopilotCodeReviewSourceKind {
    CUSTOM_INSTRUCTIONS("CUSTOM_INSTRUCTIONS"),
    MCP("MCP"),
    SKILL("SKILL"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<CopilotCodeReviewSourceKind> VALUE_INDEX =
            EnumUtils.index(CopilotCodeReviewSourceKind.class, CopilotCodeReviewSourceKind::value);

    private final String value;

    CopilotCodeReviewSourceKind(final String value) {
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
    public static CopilotCodeReviewSourceKind of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
