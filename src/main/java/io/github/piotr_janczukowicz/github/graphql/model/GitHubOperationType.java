package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOperationType {
    ACCESS("ACCESS"),
    AUTHENTICATION("AUTHENTICATION"),
    CREATE("CREATE"),
    MODIFY("MODIFY"),
    REMOVE("REMOVE"),
    RESTORE("RESTORE"),
    TRANSFER("TRANSFER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOperationType> VALUE_INDEX =
            EnumUtils.index(GitHubOperationType.class, GitHubOperationType::value);

    private final String value;

    GitHubOperationType(final String value) {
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
    public static GitHubOperationType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
