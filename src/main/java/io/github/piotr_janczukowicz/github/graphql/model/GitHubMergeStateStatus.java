package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubMergeStateStatus {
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

    private static final EnumUtils.ValueIndex<GitHubMergeStateStatus> VALUE_INDEX =
            EnumUtils.index(GitHubMergeStateStatus.class, GitHubMergeStateStatus::value);

    private final String value;

    GitHubMergeStateStatus(final String value) {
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
    public static GitHubMergeStateStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
