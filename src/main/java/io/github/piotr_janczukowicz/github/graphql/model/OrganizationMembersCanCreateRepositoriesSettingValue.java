package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum OrganizationMembersCanCreateRepositoriesSettingValue {
    ALL("ALL"),
    DISABLED("DISABLED"),
    INTERNAL("INTERNAL"),
    PRIVATE("PRIVATE");

    private static final EnumUtils.ValueIndex<OrganizationMembersCanCreateRepositoriesSettingValue> VALUE_INDEX =
            EnumUtils.index(
                    OrganizationMembersCanCreateRepositoriesSettingValue.class,
                    OrganizationMembersCanCreateRepositoriesSettingValue::value);

    private final String value;

    OrganizationMembersCanCreateRepositoriesSettingValue(final String value) {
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
    public static OrganizationMembersCanCreateRepositoriesSettingValue of(final String value) {
        return VALUE_INDEX.require(value, "organization members can create repositories setting value");
    }
}
