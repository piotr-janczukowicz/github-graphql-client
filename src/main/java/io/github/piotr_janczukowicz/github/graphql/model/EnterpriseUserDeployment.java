package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum EnterpriseUserDeployment {
    CLOUD("CLOUD"),
    SERVER("SERVER");

    private static final EnumUtils.ValueIndex<EnterpriseUserDeployment> VALUE_INDEX =
            EnumUtils.index(EnterpriseUserDeployment.class, EnterpriseUserDeployment::value);

    private final String value;

    EnterpriseUserDeployment(final String value) {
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
    public static EnterpriseUserDeployment of(final String value) {
        return VALUE_INDEX.require(value, "enterprise user deployment");
    }
}
