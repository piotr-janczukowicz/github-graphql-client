package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryCopilotCodeReviewEffortSettingTest
        extends AbstractClosedStringEnumTest<GitHubRepositoryCopilotCodeReviewEffortSetting> {

    GitHubRepositoryCopilotCodeReviewEffortSettingTest() {
        super(
                GitHubRepositoryCopilotCodeReviewEffortSetting.class,
                GitHubRepositoryCopilotCodeReviewEffortSetting::of,
                GitHubRepositoryCopilotCodeReviewEffortSetting::value,
                "unknown-value");
    }
}
