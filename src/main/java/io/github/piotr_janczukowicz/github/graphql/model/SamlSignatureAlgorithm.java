package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum SamlSignatureAlgorithm {
    RSA_SHA1("RSA_SHA1"),
    RSA_SHA256("RSA_SHA256"),
    RSA_SHA384("RSA_SHA384"),
    RSA_SHA512("RSA_SHA512"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<SamlSignatureAlgorithm> VALUE_INDEX =
            EnumUtils.index(SamlSignatureAlgorithm.class, constant -> constant.value);

    private final String value;

    SamlSignatureAlgorithm(final String value) {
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
    public static SamlSignatureAlgorithm of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
