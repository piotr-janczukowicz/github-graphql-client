package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class CheckRunTypeTest extends AbstractClosedStringEnumTest<CheckRunType> {

    CheckRunTypeTest() {
        super(CheckRunType.class, CheckRunType::of, CheckRunType::value, "unknown-value");
    }
}
