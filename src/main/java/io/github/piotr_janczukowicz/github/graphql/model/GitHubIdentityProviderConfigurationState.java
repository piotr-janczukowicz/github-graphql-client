package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIdentityProviderConfigurationState {
    CONFIGURED("CONFIGURED"),
    ENFORCED("ENFORCED"),
    UNCONFIGURED("UNCONFIGURED");

    private static final EnumUtils.ValueIndex<GitHubIdentityProviderConfigurationState> VALUE_INDEX = EnumUtils.index(
            GitHubIdentityProviderConfigurationState.class, GitHubIdentityProviderConfigurationState::value);

    private final String value;

    GitHubIdentityProviderConfigurationState(final String value) {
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
    public static GitHubIdentityProviderConfigurationState of(final String value) {
        return VALUE_INDEX.require(value, "identity provider configuration state");
    }
}
