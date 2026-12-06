package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubAuditLogOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubAuditLogOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubAuditLogOrderField.class, GitHubAuditLogOrderField::value);

    private final String value;

    GitHubAuditLogOrderField(final String value) {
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
    public static GitHubAuditLogOrderField of(final String value) {
        return VALUE_INDEX.require(value, "audit log order field");
    }
}
