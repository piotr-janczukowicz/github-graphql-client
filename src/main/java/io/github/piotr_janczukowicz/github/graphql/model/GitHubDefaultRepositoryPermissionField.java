package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDefaultRepositoryPermissionField {
    ADMIN("ADMIN"),
    NONE("NONE"),
    READ("READ"),
    WRITE("WRITE");

    private static final EnumUtils.ValueIndex<GitHubDefaultRepositoryPermissionField> VALUE_INDEX = EnumUtils.index(
            GitHubDefaultRepositoryPermissionField.class, GitHubDefaultRepositoryPermissionField::value);

    private final String value;

    GitHubDefaultRepositoryPermissionField(final String value) {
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
    public static GitHubDefaultRepositoryPermissionField of(final String value) {
        return VALUE_INDEX.require(value, "default repository permission field");
    }
}
