package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OperationTypeTest extends AbstractOpenStringEnumTest<OperationType> {

    OperationTypeTest() {
        super(
                OperationType.class,
                OperationType::of,
                OperationType::value,
                "unknown-value",
                OperationType.UNRECOGNIZED);
    }
}
