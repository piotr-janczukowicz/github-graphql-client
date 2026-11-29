package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum VerifiableDomainOrderField {
    CREATED_AT("CREATED_AT"),
    DOMAIN("DOMAIN");

    private static final EnumUtils.ValueIndex<VerifiableDomainOrderField> VALUE_INDEX =
            EnumUtils.index(VerifiableDomainOrderField.class, VerifiableDomainOrderField::value);

    private final String value;

    VerifiableDomainOrderField(final String value) {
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
    public static VerifiableDomainOrderField of(final String value) {
        return VALUE_INDEX.require(value, "verifiable domain order field");
    }
}
