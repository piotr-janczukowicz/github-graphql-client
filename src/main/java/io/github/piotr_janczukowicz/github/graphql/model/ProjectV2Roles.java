package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum ProjectV2Roles {
    ADMIN("ADMIN"),
    NONE("NONE"),
    READER("READER"),
    WRITER("WRITER");

    private static final EnumUtils.ValueIndex<ProjectV2Roles> VALUE_INDEX =
            EnumUtils.index(ProjectV2Roles.class, ProjectV2Roles::value);

    private final String value;

    ProjectV2Roles(final String value) {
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
    public static ProjectV2Roles of(final String value) {
        return VALUE_INDEX.require(value, "project v2 roles");
    }
}
