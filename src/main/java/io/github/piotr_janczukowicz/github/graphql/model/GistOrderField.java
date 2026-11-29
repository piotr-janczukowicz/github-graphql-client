package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GistOrderField {
    CREATED_AT("CREATED_AT"),
    PUSHED_AT("PUSHED_AT"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<GistOrderField> VALUE_INDEX =
            EnumUtils.index(GistOrderField.class, GistOrderField::value);

    private final String value;

    GistOrderField(final String value) {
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
    public static GistOrderField of(final String value) {
        return VALUE_INDEX.require(value, "gist order field");
    }
}
