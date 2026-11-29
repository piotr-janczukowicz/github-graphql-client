package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum SponsorshipNewsletterOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<SponsorshipNewsletterOrderField> VALUE_INDEX =
            EnumUtils.index(SponsorshipNewsletterOrderField.class, SponsorshipNewsletterOrderField::value);

    private final String value;

    SponsorshipNewsletterOrderField(final String value) {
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
    public static SponsorshipNewsletterOrderField of(final String value) {
        return VALUE_INDEX.require(value, "sponsorship newsletter order field");
    }
}
