package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum ProjectV2OrderField {
    CREATED_AT("CREATED_AT"),
    NUMBER("NUMBER"),
    TITLE("TITLE"),
    UPDATED_AT("UPDATED_AT");

    private static final EnumUtils.ValueIndex<ProjectV2OrderField> VALUE_INDEX =
            EnumUtils.index(ProjectV2OrderField.class, ProjectV2OrderField::value);

    private final String value;

    ProjectV2OrderField(final String value) {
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
    public static ProjectV2OrderField of(final String value) {
        return VALUE_INDEX.require(value, "project v2 order field");
    }
}
