package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationCopilotCodeReviewEffortSettingTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationCopilotCodeReviewEffortSetting> {

    GitHubOrganizationCopilotCodeReviewEffortSettingTest() {
        super(
                GitHubOrganizationCopilotCodeReviewEffortSetting.class,
                GitHubOrganizationCopilotCodeReviewEffortSetting::of,
                GitHubOrganizationCopilotCodeReviewEffortSetting::value,
                "unknown-value");
    }
}
