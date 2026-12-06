package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRefOrderField {
    ALPHABETICAL("ALPHABETICAL"),
    TAG_COMMIT_DATE("TAG_COMMIT_DATE");

    private static final EnumUtils.ValueIndex<GitHubRefOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubRefOrderField.class, GitHubRefOrderField::value);

    private final String value;

    GitHubRefOrderField(final String value) {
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
    public static GitHubRefOrderField of(final String value) {
        return VALUE_INDEX.require(value, "ref order field");
    }
}
