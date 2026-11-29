package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum ProjectV2ItemArchivedState {
    ARCHIVED("ARCHIVED"),
    NOT_ARCHIVED("NOT_ARCHIVED");

    private static final EnumUtils.ValueIndex<ProjectV2ItemArchivedState> VALUE_INDEX =
            EnumUtils.index(ProjectV2ItemArchivedState.class, ProjectV2ItemArchivedState::value);

    private final String value;

    ProjectV2ItemArchivedState(final String value) {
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
    public static ProjectV2ItemArchivedState of(final String value) {
        return VALUE_INDEX.require(value, "project v2 item archived state");
    }
}
