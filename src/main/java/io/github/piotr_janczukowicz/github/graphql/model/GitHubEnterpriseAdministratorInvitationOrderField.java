package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubEnterpriseAdministratorInvitationOrderField {
    CREATED_AT("CREATED_AT");

    private static final EnumUtils.ValueIndex<GitHubEnterpriseAdministratorInvitationOrderField> VALUE_INDEX =
            EnumUtils.index(
                    GitHubEnterpriseAdministratorInvitationOrderField.class,
                    GitHubEnterpriseAdministratorInvitationOrderField::value);

    private final String value;

    GitHubEnterpriseAdministratorInvitationOrderField(final String value) {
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
    public static GitHubEnterpriseAdministratorInvitationOrderField of(final String value) {
        return VALUE_INDEX.require(value, "enterprise administrator invitation order field");
    }
}
