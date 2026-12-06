package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseMembersCanCreateRepositoriesSettingValue {
    ALL("ALL"),
    DISABLED("DISABLED"),
    NO_POLICY("NO_POLICY"),
    PRIVATE("PRIVATE"),
    PUBLIC("PUBLIC"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseMembersCanCreateRepositoriesSettingValue> VALUE_INDEX =
            EnumUtils.index(GitHubEnterpriseMembersCanCreateRepositoriesSettingValue.class, constant -> constant.value);

    private final String value;

    GitHubEnterpriseMembersCanCreateRepositoriesSettingValue(final String value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalArgumentException if this is {@link #UNRECOGNIZED}
     */
    public String value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalArgumentException("UNRECOGNIZED cannot be sent");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubEnterpriseMembersCanCreateRepositoriesSettingValue of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
