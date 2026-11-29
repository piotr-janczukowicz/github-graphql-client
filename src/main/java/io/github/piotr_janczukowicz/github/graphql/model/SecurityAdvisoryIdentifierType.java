package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum SecurityAdvisoryIdentifierType {
    CVE("CVE"),
    GHSA("GHSA");

    private static final EnumUtils.ValueIndex<SecurityAdvisoryIdentifierType> VALUE_INDEX =
            EnumUtils.index(SecurityAdvisoryIdentifierType.class, SecurityAdvisoryIdentifierType::value);

    private final String value;

    SecurityAdvisoryIdentifierType(final String value) {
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
    public static SecurityAdvisoryIdentifierType of(final String value) {
        return VALUE_INDEX.require(value, "security advisory identifier type");
    }
}
