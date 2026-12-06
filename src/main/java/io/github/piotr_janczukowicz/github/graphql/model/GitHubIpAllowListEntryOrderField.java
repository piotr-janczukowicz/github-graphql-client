package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIpAllowListEntryOrderField {
    ALLOW_LIST_VALUE("ALLOW_LIST_VALUE"),
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubIpAllowListEntryOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubIpAllowListEntryOrderField.class, GitHubIpAllowListEntryOrderField::value);

    private final String value;

    GitHubIpAllowListEntryOrderField(final String value) {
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
    public static GitHubIpAllowListEntryOrderField of(final String value) {
        return VALUE_INDEX.require(value, "ip allow list entry order field");
    }
}
