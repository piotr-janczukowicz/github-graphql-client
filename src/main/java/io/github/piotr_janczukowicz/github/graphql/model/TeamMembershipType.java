package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum TeamMembershipType {
    ALL("ALL"),
    CHILD_TEAM("CHILD_TEAM"),
    IMMEDIATE("IMMEDIATE");

    private static final EnumUtils.ValueIndex<TeamMembershipType> VALUE_INDEX =
            EnumUtils.index(TeamMembershipType.class, TeamMembershipType::value);

    private final String value;

    TeamMembershipType(final String value) {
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
    public static TeamMembershipType of(final String value) {
        return VALUE_INDEX.require(value, "team membership type");
    }
}
