package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum ContributionLevel {
    FIRST_QUARTILE("FIRST_QUARTILE"),
    FOURTH_QUARTILE("FOURTH_QUARTILE"),
    NONE("NONE"),
    SECOND_QUARTILE("SECOND_QUARTILE"),
    THIRD_QUARTILE("THIRD_QUARTILE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<ContributionLevel> VALUE_INDEX =
            EnumUtils.index(ContributionLevel.class, ContributionLevel::value);

    private final String value;

    ContributionLevel(final String value) {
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
    public static ContributionLevel of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
