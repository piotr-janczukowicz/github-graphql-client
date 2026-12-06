package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2CustomFieldType {
    DATE("DATE"),
    ITERATION("ITERATION"),
    MULTI_SELECT("MULTI_SELECT"),
    NUMBER("NUMBER"),
    SINGLE_SELECT("SINGLE_SELECT"),
    TEXT("TEXT");

    private static final EnumUtils.ValueIndex<GitHubProjectV2CustomFieldType> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2CustomFieldType.class, GitHubProjectV2CustomFieldType::value);

    private final String value;

    GitHubProjectV2CustomFieldType(final String value) {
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
    public static GitHubProjectV2CustomFieldType of(final String value) {
        return VALUE_INDEX.require(value, "project v2 custom field type");
    }
}
