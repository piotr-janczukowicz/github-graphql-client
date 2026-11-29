package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum RepositoryMigrationOrderDirection {
    ASC("ASC"),
    DESC("DESC");

    private static final EnumUtils.ValueIndex<RepositoryMigrationOrderDirection> VALUE_INDEX =
            EnumUtils.index(RepositoryMigrationOrderDirection.class, RepositoryMigrationOrderDirection::value);

    private final String value;

    RepositoryMigrationOrderDirection(final String value) {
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
    public static RepositoryMigrationOrderDirection of(final String value) {
        return VALUE_INDEX.require(value, "repository migration order direction");
    }
}
