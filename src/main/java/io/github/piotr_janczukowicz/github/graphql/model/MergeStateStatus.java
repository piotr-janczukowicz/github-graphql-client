package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum MergeStateStatus {
    BEHIND("BEHIND"),
    BLOCKED("BLOCKED"),
    CLEAN("CLEAN"),
    DIRTY("DIRTY"),
    @Deprecated
    DRAFT("DRAFT"),
    HAS_HOOKS("HAS_HOOKS"),
    UNKNOWN("UNKNOWN"),
    UNSTABLE("UNSTABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<MergeStateStatus> VALUE_INDEX =
            EnumUtils.index(MergeStateStatus.class, MergeStateStatus::value);

    private final String value;

    MergeStateStatus(final String value) {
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
    public static MergeStateStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
