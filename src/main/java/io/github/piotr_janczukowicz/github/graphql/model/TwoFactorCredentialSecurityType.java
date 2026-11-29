package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum TwoFactorCredentialSecurityType {
    DISABLED("DISABLED"),
    INSECURE("INSECURE"),
    SECURE("SECURE");

    private static final EnumUtils.ValueIndex<TwoFactorCredentialSecurityType> VALUE_INDEX =
            EnumUtils.index(TwoFactorCredentialSecurityType.class, TwoFactorCredentialSecurityType::value);

    private final String value;

    TwoFactorCredentialSecurityType(final String value) {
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
    public static TwoFactorCredentialSecurityType of(final String value) {
        return VALUE_INDEX.require(value, "two factor credential security type");
    }
}
