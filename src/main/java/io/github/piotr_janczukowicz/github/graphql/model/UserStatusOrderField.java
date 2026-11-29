package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum UserStatusOrderField {
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<UserStatusOrderField> VALUE_INDEX =
            EnumUtils.index(UserStatusOrderField.class, UserStatusOrderField::value);

    private final String value;

    UserStatusOrderField(final String value) {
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
    public static UserStatusOrderField of(final String value) {
        return VALUE_INDEX.require(value, "user status order field");
    }
}
