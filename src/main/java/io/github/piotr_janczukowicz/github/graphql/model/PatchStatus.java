package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PatchStatus {
    ADDED("ADDED"),
    CHANGED("CHANGED"),
    COPIED("COPIED"),
    DELETED("DELETED"),
    MODIFIED("MODIFIED"),
    RENAMED("RENAMED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<PatchStatus> VALUE_INDEX =
            EnumUtils.index(PatchStatus.class, PatchStatus::value);

    private final String value;

    PatchStatus(final String value) {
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
    public static PatchStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
