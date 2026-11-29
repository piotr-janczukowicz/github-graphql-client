package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum ActorType {
    TEAM("TEAM"),
    USER("USER");

    private static final EnumUtils.ValueIndex<ActorType> VALUE_INDEX =
            EnumUtils.index(ActorType.class, ActorType::value);

    private final String value;

    ActorType(final String value) {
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
    public static ActorType of(final String value) {
        return VALUE_INDEX.require(value, "actor type");
    }
}
