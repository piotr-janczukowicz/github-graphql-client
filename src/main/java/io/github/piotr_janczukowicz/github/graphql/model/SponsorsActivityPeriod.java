package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum SponsorsActivityPeriod {
    ALL("ALL"),
    DAY("DAY"),
    MONTH("MONTH"),
    WEEK("WEEK");

    private static final EnumUtils.ValueIndex<SponsorsActivityPeriod> VALUE_INDEX =
            EnumUtils.index(SponsorsActivityPeriod.class, SponsorsActivityPeriod::value);

    private final String value;

    SponsorsActivityPeriod(final String value) {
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
    public static SponsorsActivityPeriod of(final String value) {
        return VALUE_INDEX.require(value, "sponsors activity period");
    }
}
