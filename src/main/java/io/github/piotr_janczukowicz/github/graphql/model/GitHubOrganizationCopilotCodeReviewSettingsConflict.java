package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationCopilotCodeReviewSettingsConflict {
    SETTING_NOT_EDITABLE("SETTING_NOT_EDITABLE"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrganizationCopilotCodeReviewSettingsConflict> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationCopilotCodeReviewSettingsConflict.class,
                    GitHubOrganizationCopilotCodeReviewSettingsConflict::value);

    private final String value;

    GitHubOrganizationCopilotCodeReviewSettingsConflict(final String value) {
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
    public static GitHubOrganizationCopilotCodeReviewSettingsConflict of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
