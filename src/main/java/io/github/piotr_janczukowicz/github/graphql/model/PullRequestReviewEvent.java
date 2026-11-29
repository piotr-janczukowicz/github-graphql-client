package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PullRequestReviewEvent {
    APPROVE("APPROVE"),
    COMMENT("COMMENT"),
    DISMISS("DISMISS"),
    REQUEST_CHANGES("REQUEST_CHANGES");

    private static final EnumUtils.ValueIndex<PullRequestReviewEvent> VALUE_INDEX =
            EnumUtils.index(PullRequestReviewEvent.class, PullRequestReviewEvent::value);

    private final String value;

    PullRequestReviewEvent(final String value) {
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
    public static PullRequestReviewEvent of(final String value) {
        return VALUE_INDEX.require(value, "pull request review event");
    }
}
