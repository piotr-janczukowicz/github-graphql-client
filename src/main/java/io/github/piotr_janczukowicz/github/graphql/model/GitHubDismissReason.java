package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDismissReason {
    FIX_STARTED("FIX_STARTED"),
    INACCURATE("INACCURATE"),
    NOT_USED("NOT_USED"),
    NO_BANDWIDTH("NO_BANDWIDTH"),
    TOLERABLE_RISK("TOLERABLE_RISK");

    private static final EnumUtils.ValueIndex<GitHubDismissReason> VALUE_INDEX =
            EnumUtils.index(GitHubDismissReason.class, GitHubDismissReason::value);

    private final String value;

    GitHubDismissReason(final String value) {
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
    public static GitHubDismissReason of(final String value) {
        return VALUE_INDEX.require(value, "dismiss reason");
    }
}
