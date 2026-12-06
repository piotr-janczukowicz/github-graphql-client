package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubThreadSubscriptionState {
    DISABLED("DISABLED"),
    IGNORING_LIST("IGNORING_LIST"),
    IGNORING_THREAD("IGNORING_THREAD"),
    NONE("NONE"),
    SUBSCRIBED_TO_LIST("SUBSCRIBED_TO_LIST"),
    SUBSCRIBED_TO_THREAD("SUBSCRIBED_TO_THREAD"),
    SUBSCRIBED_TO_THREAD_EVENTS("SUBSCRIBED_TO_THREAD_EVENTS"),
    SUBSCRIBED_TO_THREAD_TYPE("SUBSCRIBED_TO_THREAD_TYPE"),
    UNAVAILABLE("UNAVAILABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubThreadSubscriptionState> VALUE_INDEX =
            EnumUtils.index(GitHubThreadSubscriptionState.class, GitHubThreadSubscriptionState::value);

    private final String value;

    GitHubThreadSubscriptionState(final String value) {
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
    public static GitHubThreadSubscriptionState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
