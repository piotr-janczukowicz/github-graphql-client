package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseTeamOrganizationSelectionType {
    ALL("ALL"),
    DISABLED("DISABLED"),
    SELECTED("SELECTED"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseTeamOrganizationSelectionType> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseTeamOrganizationSelectionType.class,
                    GitHubEnterpriseTeamOrganizationSelectionType::value);

    private final String value;

    GitHubEnterpriseTeamOrganizationSelectionType(final String value) {
        this.value = value;
    }

    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    public static GitHubEnterpriseTeamOrganizationSelectionType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
