package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum MergeQueueMergingStrategy {
    ALLGREEN("ALLGREEN"),
    HEADGREEN("HEADGREEN"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<MergeQueueMergingStrategy> VALUE_INDEX =
            EnumUtils.index(MergeQueueMergingStrategy.class, MergeQueueMergingStrategy::value);

    private final String value;

    MergeQueueMergingStrategy(final String value) {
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
    public static MergeQueueMergingStrategy of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
