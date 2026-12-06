package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2FieldType {
    ASSIGNEES("ASSIGNEES"),
    CLOSED("CLOSED"),
    CREATED("CREATED"),
    DATE("DATE"),
    ISSUE_TYPE("ISSUE_TYPE"),
    ITERATION("ITERATION"),
    LABELS("LABELS"),
    LINKED_PULL_REQUESTS("LINKED_PULL_REQUESTS"),
    MILESTONE("MILESTONE"),
    MULTI_SELECT("MULTI_SELECT"),
    NUMBER("NUMBER"),
    PARENT_ISSUE("PARENT_ISSUE"),
    REPOSITORY("REPOSITORY"),
    REVIEWERS("REVIEWERS"),
    SINGLE_SELECT("SINGLE_SELECT"),
    SUB_ISSUES_PROGRESS("SUB_ISSUES_PROGRESS"),
    TEXT("TEXT"),
    TITLE("TITLE"),
    TRACKED_BY("TRACKED_BY"),
    TRACKS("TRACKS"),
    UPDATED("UPDATED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectV2FieldType> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2FieldType.class, GitHubProjectV2FieldType::value);

    private final String value;

    GitHubProjectV2FieldType(final String value) {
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
    public static GitHubProjectV2FieldType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
