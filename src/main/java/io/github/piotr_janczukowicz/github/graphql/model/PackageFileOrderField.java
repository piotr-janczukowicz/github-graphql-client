package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PackageFileOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<PackageFileOrderField> VALUE_INDEX =
            EnumUtils.index(PackageFileOrderField.class, PackageFileOrderField::value);

    private final String value;

    PackageFileOrderField(final String value) {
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
    public static PackageFileOrderField of(final String value) {
        return VALUE_INDEX.require(value, "package file order field");
    }
}
