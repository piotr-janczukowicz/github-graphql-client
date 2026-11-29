package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class DismissReasonTest extends AbstractClosedStringEnumTest<DismissReason> {

    DismissReasonTest() {
        super(DismissReason.class, DismissReason::of, DismissReason::value, "unknown-value");
    }
}
