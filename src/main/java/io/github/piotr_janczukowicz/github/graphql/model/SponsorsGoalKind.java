package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum SponsorsGoalKind {
    MONTHLY_SPONSORSHIP_AMOUNT("MONTHLY_SPONSORSHIP_AMOUNT"),
    TOTAL_SPONSORS_COUNT("TOTAL_SPONSORS_COUNT"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<SponsorsGoalKind> VALUE_INDEX =
            EnumUtils.index(SponsorsGoalKind.class, SponsorsGoalKind::value);

    private final String value;

    SponsorsGoalKind(final String value) {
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
    public static SponsorsGoalKind of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
