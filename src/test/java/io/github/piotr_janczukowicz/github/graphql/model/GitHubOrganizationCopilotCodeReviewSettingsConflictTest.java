package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewSettingsConflictTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCopilotCodeReviewSettingsConflict> {

    GitHubOrganizationCopilotCodeReviewSettingsConflictTest() {
        super(
                GitHubOrganizationCopilotCodeReviewSettingsConflict.class,
                GitHubOrganizationCopilotCodeReviewSettingsConflict::of,
                GitHubOrganizationCopilotCodeReviewSettingsConflict::value,
                "unknown-value",
                GitHubOrganizationCopilotCodeReviewSettingsConflict.UNRECOGNIZED);
    }
}
