package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubMergeQueueEntryState {
    AWAITING_CHECKS("AWAITING_CHECKS"),
    LOCKED("LOCKED"),
    MERGEABLE("MERGEABLE"),
    QUEUED("QUEUED"),
    UNMERGEABLE("UNMERGEABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubMergeQueueEntryState> VALUE_INDEX =
            EnumUtils.index(GitHubMergeQueueEntryState.class, GitHubMergeQueueEntryState::value);

    private final String value;

    GitHubMergeQueueEntryState(final String value) {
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
    public static GitHubMergeQueueEntryState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
