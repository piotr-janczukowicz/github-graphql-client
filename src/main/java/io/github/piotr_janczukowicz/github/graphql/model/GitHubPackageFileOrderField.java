package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPackageFileOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubPackageFileOrderField> VALUE_INDEX =
            EnumUtils.index(GitHubPackageFileOrderField.class, GitHubPackageFileOrderField::value);

    private final String value;

    GitHubPackageFileOrderField(final String value) {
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
    public static GitHubPackageFileOrderField of(final String value) {
        return VALUE_INDEX.require(value, "package file order field");
    }
}
