package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PinnedDiscussionPattern {
    CHEVRON_UP("CHEVRON_UP"),
    DOT("DOT"),
    DOT_FILL("DOT_FILL"),
    HEART_FILL("HEART_FILL"),
    PLUS("PLUS"),
    ZAP("ZAP"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<PinnedDiscussionPattern> VALUE_INDEX =
            EnumUtils.index(PinnedDiscussionPattern.class, PinnedDiscussionPattern::value);

    private final String value;

    PinnedDiscussionPattern(final String value) {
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
    public static PinnedDiscussionPattern of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
