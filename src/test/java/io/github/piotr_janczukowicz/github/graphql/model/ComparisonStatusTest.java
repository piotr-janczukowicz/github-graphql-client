package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class ComparisonStatusTest extends AbstractOpenStringEnumTest<ComparisonStatus> {

    ComparisonStatusTest() {
        super(
                ComparisonStatus.class,
                ComparisonStatus::of,
                ComparisonStatus::value,
                "unknown-value",
                ComparisonStatus.UNRECOGNIZED);
    }
}
