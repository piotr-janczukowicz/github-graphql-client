package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum ReportedContentClassifiers {
    ABUSE("ABUSE"),
    DUPLICATE("DUPLICATE"),
    LOW_QUALITY("LOW_QUALITY"),
    OFF_TOPIC("OFF_TOPIC"),
    OUTDATED("OUTDATED"),
    RESOLVED("RESOLVED"),
    SPAM("SPAM");

    private static final EnumUtils.ValueIndex<ReportedContentClassifiers> VALUE_INDEX =
            EnumUtils.index(ReportedContentClassifiers.class, ReportedContentClassifiers::value);

    private final String value;

    ReportedContentClassifiers(final String value) {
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
    public static ReportedContentClassifiers of(final String value) {
        return VALUE_INDEX.require(value, "reported content classifiers");
    }
}
