package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PullRequestReviewThreadResolutionReason {
    ADDRESSED("ADDRESSED"),
    INVALID("INVALID"),
    WONT_FIX("WONT_FIX");

    private static final EnumUtils.ValueIndex<PullRequestReviewThreadResolutionReason> VALUE_INDEX = EnumUtils.index(
            PullRequestReviewThreadResolutionReason.class, PullRequestReviewThreadResolutionReason::value);

    private final String value;

    PullRequestReviewThreadResolutionReason(final String value) {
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
    public static PullRequestReviewThreadResolutionReason of(final String value) {
        return VALUE_INDEX.require(value, "pull request review thread resolution reason");
    }
}
