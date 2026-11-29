package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum CommitContributionOrderField {
    COMMIT_COUNT("COMMIT_COUNT"),
    OCCURRED_AT("OCCURRED_AT");

    private static final EnumUtils.ValueIndex<CommitContributionOrderField> VALUE_INDEX =
            EnumUtils.index(CommitContributionOrderField.class, CommitContributionOrderField::value);

    private final String value;

    CommitContributionOrderField(final String value) {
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
    public static CommitContributionOrderField of(final String value) {
        return VALUE_INDEX.require(value, "commit contribution order field");
    }
}
