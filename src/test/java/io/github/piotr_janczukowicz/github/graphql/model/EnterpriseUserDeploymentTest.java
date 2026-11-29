package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class EnterpriseUserDeploymentTest extends AbstractClosedStringEnumTest<EnterpriseUserDeployment> {

    EnterpriseUserDeploymentTest() {
        super(
                EnterpriseUserDeployment.class,
                EnterpriseUserDeployment::of,
                EnterpriseUserDeployment::value,
                "unknown-value");
    }
}
