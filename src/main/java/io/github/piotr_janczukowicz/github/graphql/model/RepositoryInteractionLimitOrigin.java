package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum RepositoryInteractionLimitOrigin {
    ORGANIZATION("ORGANIZATION"),
    REPOSITORY("REPOSITORY"),
    USER("USER"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<RepositoryInteractionLimitOrigin> VALUE_INDEX =
            EnumUtils.index(RepositoryInteractionLimitOrigin.class, RepositoryInteractionLimitOrigin::value);

    private final String value;

    RepositoryInteractionLimitOrigin(final String value) {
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
    public static RepositoryInteractionLimitOrigin of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
