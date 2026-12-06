package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationMembersCanCreateRepositoriesSettingValue {
    ALL("ALL"),
    DISABLED("DISABLED"),
    INTERNAL("INTERNAL"),
    PRIVATE("PRIVATE");

    private static final EnumUtils.ValueIndex<GitHubOrganizationMembersCanCreateRepositoriesSettingValue> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationMembersCanCreateRepositoriesSettingValue.class,
                    GitHubOrganizationMembersCanCreateRepositoriesSettingValue::value);

    private final String value;

    GitHubOrganizationMembersCanCreateRepositoriesSettingValue(final String value) {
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
    public static GitHubOrganizationMembersCanCreateRepositoriesSettingValue of(final String value) {
        return VALUE_INDEX.require(value, "organization members can create repositories setting value");
    }
}
