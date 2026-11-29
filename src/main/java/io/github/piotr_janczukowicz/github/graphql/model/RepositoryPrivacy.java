package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum RepositoryPrivacy {
    PRIVATE("PRIVATE"),
    PUBLIC("PUBLIC");

    private static final EnumUtils.ValueIndex<RepositoryPrivacy> VALUE_INDEX =
            EnumUtils.index(RepositoryPrivacy.class, RepositoryPrivacy::value);

    private final String value;

    RepositoryPrivacy(final String value) {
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
    public static RepositoryPrivacy of(final String value) {
        return VALUE_INDEX.require(value, "repository privacy");
    }
}
