package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum SquashMergeCommitMessage {
    BLANK("BLANK"),
    COMMIT_MESSAGES("COMMIT_MESSAGES"),
    PR_BODY("PR_BODY"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<SquashMergeCommitMessage> VALUE_INDEX =
            EnumUtils.index(SquashMergeCommitMessage.class, SquashMergeCommitMessage::value);

    private final String value;

    SquashMergeCommitMessage(final String value) {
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
    public static SquashMergeCommitMessage of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
