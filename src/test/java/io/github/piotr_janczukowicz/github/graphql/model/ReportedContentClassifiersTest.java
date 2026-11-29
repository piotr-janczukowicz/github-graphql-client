package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class ReportedContentClassifiersTest extends AbstractClosedStringEnumTest<ReportedContentClassifiers> {

    ReportedContentClassifiersTest() {
        super(
                ReportedContentClassifiers.class,
                ReportedContentClassifiers::of,
                ReportedContentClassifiers::value,
                "unknown-value");
    }
}
