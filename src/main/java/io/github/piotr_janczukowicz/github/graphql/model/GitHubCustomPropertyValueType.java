package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCustomPropertyValueType {
    MULTI_SELECT("MULTI_SELECT"),
    SINGLE_SELECT("SINGLE_SELECT"),
    STRING("STRING"),
    TRUE_FALSE("TRUE_FALSE"),
    URL("URL"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCustomPropertyValueType> VALUE_INDEX =
            EnumUtils.index(GitHubCustomPropertyValueType.class, constant -> constant.value);

    private final String value;

    GitHubCustomPropertyValueType(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubCustomPropertyValueType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
