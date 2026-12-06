package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubOrganizationCopilotCodeReviewPolicyManager {
    ENTERPRISE("ENTERPRISE"),
    ORGANIZATION("ORGANIZATION"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubOrganizationCopilotCodeReviewPolicyManager> VALUE_INDEX =
            EnumUtils.index(
                    GitHubOrganizationCopilotCodeReviewPolicyManager.class,
                    GitHubOrganizationCopilotCodeReviewPolicyManager::value);

    private final String value;

    GitHubOrganizationCopilotCodeReviewPolicyManager(final String value) {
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
    public static GitHubOrganizationCopilotCodeReviewPolicyManager of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
