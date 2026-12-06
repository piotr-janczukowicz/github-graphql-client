package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorsActivityPeriod {
    ALL("ALL"),
    DAY("DAY"),
    MONTH("MONTH"),
    WEEK("WEEK");

    private static final EnumUtils.ValueIndex<GitHubSponsorsActivityPeriod> VALUE_INDEX =
            EnumUtils.index(GitHubSponsorsActivityPeriod.class, GitHubSponsorsActivityPeriod::value);

    private final String value;

    GitHubSponsorsActivityPeriod(final String value) {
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
    public static GitHubSponsorsActivityPeriod of(final String value) {
        return VALUE_INDEX.require(value, "sponsors activity period");
    }
}
