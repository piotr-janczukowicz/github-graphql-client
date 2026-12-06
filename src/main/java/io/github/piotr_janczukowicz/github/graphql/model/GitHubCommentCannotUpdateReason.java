package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCommentCannotUpdateReason {
    ARCHIVED("ARCHIVED"),
    DENIED("DENIED"),
    INSUFFICIENT_ACCESS("INSUFFICIENT_ACCESS"),
    LOCKED("LOCKED"),
    LOGIN_REQUIRED("LOGIN_REQUIRED"),
    MAINTENANCE("MAINTENANCE"),
    VERIFIED_EMAIL_REQUIRED("VERIFIED_EMAIL_REQUIRED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCommentCannotUpdateReason> VALUE_INDEX =
            EnumUtils.index(GitHubCommentCannotUpdateReason.class, GitHubCommentCannotUpdateReason::value);

    private final String value;

    GitHubCommentCannotUpdateReason(final String value) {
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
    public static GitHubCommentCannotUpdateReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
