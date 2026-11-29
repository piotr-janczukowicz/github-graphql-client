package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PackageOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<PackageOrderField> VALUE_INDEX =
            EnumUtils.index(PackageOrderField.class, PackageOrderField::value);

    private final String value;

    PackageOrderField(final String value) {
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
    public static PackageOrderField of(final String value) {
        return VALUE_INDEX.require(value, "package order field");
    }
}
