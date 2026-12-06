package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubProjectV2StatusUpdateStatus {
    AT_RISK("AT_RISK"),
    COMPLETE("COMPLETE"),
    INACTIVE("INACTIVE"),
    OFF_TRACK("OFF_TRACK"),
    ON_TRACK("ON_TRACK"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubProjectV2StatusUpdateStatus> VALUE_INDEX =
            EnumUtils.index(GitHubProjectV2StatusUpdateStatus.class, constant -> constant.value);

    private final String value;

    GitHubProjectV2StatusUpdateStatus(final String value) {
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
    public static GitHubProjectV2StatusUpdateStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
