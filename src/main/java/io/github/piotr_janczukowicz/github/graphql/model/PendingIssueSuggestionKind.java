package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum PendingIssueSuggestionKind {
    ASSIGNEE("ASSIGNEE"),
    CLOSE("CLOSE"),
    FIELD("FIELD"),
    LABEL("LABEL"),
    TYPE("TYPE");

    private static final EnumUtils.ValueIndex<PendingIssueSuggestionKind> VALUE_INDEX =
            EnumUtils.index(PendingIssueSuggestionKind.class, PendingIssueSuggestionKind::value);

    private final String value;

    PendingIssueSuggestionKind(final String value) {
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
    public static PendingIssueSuggestionKind of(final String value) {
        return VALUE_INDEX.require(value, "pending issue suggestion kind");
    }
}
