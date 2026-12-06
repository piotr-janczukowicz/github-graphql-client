package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubMergeCommitTitle {
    MERGE_MESSAGE("MERGE_MESSAGE"),
    PR_TITLE("PR_TITLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubMergeCommitTitle> VALUE_INDEX =
            EnumUtils.index(GitHubMergeCommitTitle.class, GitHubMergeCommitTitle::value);

    private final String value;

    GitHubMergeCommitTitle(final String value) {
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
    public static GitHubMergeCommitTitle of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
