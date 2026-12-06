package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue {
    ENTERPRISE_ORGANIZATIONS("ENTERPRISE_ORGANIZATIONS"),
    ENTERPRISE_ORGANIZATIONS_USER_ACCOUNTS("ENTERPRISE_ORGANIZATIONS_USER_ACCOUNTS"),
    EVERYWHERE("EVERYWHERE"),
    SAME_ORGANIZATION("SAME_ORGANIZATION"),
    SAME_ORGANIZATION_USER_ACCOUNTS("SAME_ORGANIZATION_USER_ACCOUNTS"),
    USER_ACCOUNTS("USER_ACCOUNTS"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue> VALUE_INDEX =
            EnumUtils.index(GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue.class, constant -> constant.value);

    private final String value;

    GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue(final String value) {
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
    public static GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
