package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnvironmentPinnedFilterFieldTest extends AbstractClosedStringEnumTest<EnvironmentPinnedFilterField> {

    EnvironmentPinnedFilterFieldTest() {
        super(
                EnvironmentPinnedFilterField.class,
                EnvironmentPinnedFilterField::of,
                EnvironmentPinnedFilterField::value,
                "unknown-value");
    }
}
