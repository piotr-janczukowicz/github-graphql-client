package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class DeploymentOrderFieldTest extends AbstractClosedStringEnumTest<DeploymentOrderField> {

    DeploymentOrderFieldTest() {
        super(DeploymentOrderField.class, DeploymentOrderField::of, DeploymentOrderField::value, "unknown-value");
    }
}
