package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum ProjectColumnPurpose {
    DONE("DONE"),
    IN_PROGRESS("IN_PROGRESS"),
    TODO("TODO"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<ProjectColumnPurpose> VALUE_INDEX =
            EnumUtils.index(ProjectColumnPurpose.class, ProjectColumnPurpose::value);

    private final String value;

    ProjectColumnPurpose(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static ProjectColumnPurpose of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
