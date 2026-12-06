package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseUserDeployment {
    CLOUD("CLOUD"),
    SERVER("SERVER");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseUserDeployment> VALUE_INDEX =
            EnumUtils.index(GitHubEnterpriseUserDeployment.class, GitHubEnterpriseUserDeployment::value);

    private final String value;

    GitHubEnterpriseUserDeployment(final String value) {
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
    public static GitHubEnterpriseUserDeployment of(final String value) {
        return VALUE_INDEX.require(value, "enterprise user deployment");
    }
}
