package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum RepositoryInteractionLimitExpiry {
    ONE_DAY("ONE_DAY"),
    ONE_MONTH("ONE_MONTH"),
    ONE_WEEK("ONE_WEEK"),
    SIX_MONTHS("SIX_MONTHS"),
    THREE_DAYS("THREE_DAYS");

    private static final EnumUtils.ValueIndex<RepositoryInteractionLimitExpiry> VALUE_INDEX =
            EnumUtils.index(RepositoryInteractionLimitExpiry.class, RepositoryInteractionLimitExpiry::value);

    private final String value;

    RepositoryInteractionLimitExpiry(final String value) {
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
    public static RepositoryInteractionLimitExpiry of(final String value) {
        return VALUE_INDEX.require(value, "repository interaction limit expiry");
    }
}
