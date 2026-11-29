package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum SavedReplyOrderField {
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<SavedReplyOrderField> VALUE_INDEX =
            EnumUtils.index(SavedReplyOrderField.class, SavedReplyOrderField::value);

    private final String value;

    SavedReplyOrderField(final String value) {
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
    public static SavedReplyOrderField of(final String value) {
        return VALUE_INDEX.require(value, "saved reply order field");
    }
}
