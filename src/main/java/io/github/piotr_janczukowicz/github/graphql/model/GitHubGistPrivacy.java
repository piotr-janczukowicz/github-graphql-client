package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubGistPrivacy {
    ALL("ALL"),
    PUBLIC("PUBLIC"),
    SECRET("SECRET");

    private static final EnumUtils.ValueIndex<GitHubGistPrivacy> VALUE_INDEX =
            EnumUtils.index(GitHubGistPrivacy.class, GitHubGistPrivacy::value);

    private final String value;

    GitHubGistPrivacy(final String value) {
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
    public static GitHubGistPrivacy of(final String value) {
        return VALUE_INDEX.require(value, "gist privacy");
    }
}
