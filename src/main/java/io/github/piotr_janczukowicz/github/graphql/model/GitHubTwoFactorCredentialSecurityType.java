package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubTwoFactorCredentialSecurityType {
    DISABLED("DISABLED"),
    INSECURE("INSECURE"),
    SECURE("SECURE");

    private static final EnumUtils.ValueIndex<GitHubTwoFactorCredentialSecurityType> VALUE_INDEX =
            EnumUtils.index(GitHubTwoFactorCredentialSecurityType.class, GitHubTwoFactorCredentialSecurityType::value);

    private final String value;

    GitHubTwoFactorCredentialSecurityType(final String value) {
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
    public static GitHubTwoFactorCredentialSecurityType of(final String value) {
        return VALUE_INDEX.require(value, "two factor credential security type");
    }
}
