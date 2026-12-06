package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSponsorsActivityAction {
    CANCELLED_SPONSORSHIP("CANCELLED_SPONSORSHIP"),
    NEW_SPONSORSHIP("NEW_SPONSORSHIP"),
    PENDING_CHANGE("PENDING_CHANGE"),
    REFUND("REFUND"),
    SPONSOR_MATCH_DISABLED("SPONSOR_MATCH_DISABLED"),
    TIER_CHANGE("TIER_CHANGE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSponsorsActivityAction> VALUE_INDEX =
            EnumUtils.index(GitHubSponsorsActivityAction.class, constant -> constant.value);

    private final String value;

    GitHubSponsorsActivityAction(final String value) {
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
    public static GitHubSponsorsActivityAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
