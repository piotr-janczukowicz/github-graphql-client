package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPatchStatus {
    ADDED("ADDED"),
    CHANGED("CHANGED"),
    COPIED("COPIED"),
    DELETED("DELETED"),
    MODIFIED("MODIFIED"),
    RENAMED("RENAMED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubPatchStatus> VALUE_INDEX =
            EnumUtils.index(GitHubPatchStatus.class, GitHubPatchStatus::value);

    private final String value;

    GitHubPatchStatus(final String value) {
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
    public static GitHubPatchStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
