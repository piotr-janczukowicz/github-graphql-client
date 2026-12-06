package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2ItemType {
    DRAFT_ISSUE("DRAFT_ISSUE"),
    ISSUE("ISSUE"),
    PULL_REQUEST("PULL_REQUEST"),
    REDACTED("REDACTED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectV2ItemType> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2ItemType.class, GitHubProjectV2ItemType::value);

    private final String value;

    GitHubProjectV2ItemType(final String value) {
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
    public static GitHubProjectV2ItemType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
