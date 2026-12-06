package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDiscussionPollOptionOrderField {
    AUTHORED_ORDER("AUTHORED_ORDER"),
    VOTE_COUNT("VOTE_COUNT");

    private static final EnumUtils.ValueIndex<GitHubDiscussionPollOptionOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubDiscussionPollOptionOrderField.class, GitHubDiscussionPollOptionOrderField::value);

    private final String value;

    GitHubDiscussionPollOptionOrderField(final String value) {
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
    public static GitHubDiscussionPollOptionOrderField of(final String value) {
        return VALUE_INDEX.require(value, "discussion poll option order field");
    }
}
