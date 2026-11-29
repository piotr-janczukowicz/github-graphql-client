package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum OrgEnterpriseOwnerOrderField {
    LOGIN("LOGIN");

    private static final EnumUtils.ValueIndex<OrgEnterpriseOwnerOrderField> VALUE_INDEX =
            EnumUtils.index(OrgEnterpriseOwnerOrderField.class, OrgEnterpriseOwnerOrderField::value);

    private final String value;

    OrgEnterpriseOwnerOrderField(final String value) {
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
    public static OrgEnterpriseOwnerOrderField of(final String value) {
        return VALUE_INDEX.require(value, "org enterprise owner order field");
    }
}
