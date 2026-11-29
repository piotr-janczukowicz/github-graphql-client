package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum RepositoryCopilotCodeReviewEffortSetting {
    ADAPTIVE("ADAPTIVE"),
    BALANCED("BALANCED"),
    INHERIT("INHERIT"),
    LITE("LITE"),
    MAX("MAX");

    private static final EnumUtils.ValueIndex<RepositoryCopilotCodeReviewEffortSetting> VALUE_INDEX = EnumUtils.index(
            RepositoryCopilotCodeReviewEffortSetting.class, RepositoryCopilotCodeReviewEffortSetting::value);

    private final String value;

    RepositoryCopilotCodeReviewEffortSetting(final String value) {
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
    public static RepositoryCopilotCodeReviewEffortSetting of(final String value) {
        return VALUE_INDEX.require(value, "repository copilot code review effort setting");
    }
}
