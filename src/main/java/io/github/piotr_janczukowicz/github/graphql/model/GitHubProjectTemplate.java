package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

@Deprecated
public enum GitHubProjectTemplate {
    AUTOMATED_KANBAN_V2("AUTOMATED_KANBAN_V2"),
    AUTOMATED_REVIEWS_KANBAN("AUTOMATED_REVIEWS_KANBAN"),
    BASIC_KANBAN("BASIC_KANBAN"),
    BUG_TRIAGE("BUG_TRIAGE");

    private static final EnumUtils.ValueIndex<GitHubProjectTemplate> VALUE_INDEX =
            EnumUtils.index(GitHubProjectTemplate.class, GitHubProjectTemplate::value);

    private final String value;

    GitHubProjectTemplate(final String value) {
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
    public static GitHubProjectTemplate of(final String value) {
        return VALUE_INDEX.require(value, "project template");
    }
}
