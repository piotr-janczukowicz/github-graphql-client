package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class RepositoryCopilotCodeReviewEffortSettingTest
        extends AbstractClosedStringEnumTest<RepositoryCopilotCodeReviewEffortSetting> {

    RepositoryCopilotCodeReviewEffortSettingTest() {
        super(
                RepositoryCopilotCodeReviewEffortSetting.class,
                RepositoryCopilotCodeReviewEffortSetting::of,
                RepositoryCopilotCodeReviewEffortSetting::value,
                "unknown-value");
    }
}
