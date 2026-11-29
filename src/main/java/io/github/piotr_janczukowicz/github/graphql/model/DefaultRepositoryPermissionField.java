package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum DefaultRepositoryPermissionField {
    ADMIN("ADMIN"),
    NONE("NONE"),
    READ("READ"),
    WRITE("WRITE");

    private static final EnumUtils.ValueIndex<DefaultRepositoryPermissionField> VALUE_INDEX =
            EnumUtils.index(DefaultRepositoryPermissionField.class, DefaultRepositoryPermissionField::value);

    private final String value;

    DefaultRepositoryPermissionField(final String value) {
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
    public static DefaultRepositoryPermissionField of(final String value) {
        return VALUE_INDEX.require(value, "default repository permission field");
    }
}
