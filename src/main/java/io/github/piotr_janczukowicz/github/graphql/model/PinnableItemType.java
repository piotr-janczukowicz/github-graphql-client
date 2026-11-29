package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PinnableItemType {
    GIST("GIST"),
    ISSUE("ISSUE"),
    ORGANIZATION("ORGANIZATION"),
    PROJECT("PROJECT"),
    PULL_REQUEST("PULL_REQUEST"),
    REPOSITORY("REPOSITORY"),
    TEAM("TEAM"),
    USER("USER");

    private static final EnumUtils.ValueIndex<PinnableItemType> VALUE_INDEX =
            EnumUtils.index(PinnableItemType.class, PinnableItemType::value);

    private final String value;

    PinnableItemType(final String value) {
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
    public static PinnableItemType of(final String value) {
        return VALUE_INDEX.require(value, "pinnable item type");
    }
}
