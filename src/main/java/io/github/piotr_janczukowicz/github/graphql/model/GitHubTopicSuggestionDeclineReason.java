package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTopicSuggestionDeclineReason {
    @Deprecated
    NOT_RELEVANT("NOT_RELEVANT"),
    @Deprecated
    PERSONAL_PREFERENCE("PERSONAL_PREFERENCE"),
    @Deprecated
    TOO_GENERAL("TOO_GENERAL"),
    @Deprecated
    TOO_SPECIFIC("TOO_SPECIFIC");

    private static final EnumUtils.ValueIndex<GitHubTopicSuggestionDeclineReason> VALUE_INDEX =
            EnumUtils.index(GitHubTopicSuggestionDeclineReason.class, GitHubTopicSuggestionDeclineReason::value);

    private final String value;

    GitHubTopicSuggestionDeclineReason(final String value) {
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
    public static GitHubTopicSuggestionDeclineReason of(final String value) {
        return VALUE_INDEX.require(value, "topic suggestion decline reason");
    }
}
