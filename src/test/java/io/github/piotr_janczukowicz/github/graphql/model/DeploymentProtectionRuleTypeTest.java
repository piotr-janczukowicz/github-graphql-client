package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class DeploymentProtectionRuleTypeTest extends AbstractOpenStringEnumTest<DeploymentProtectionRuleType> {

    DeploymentProtectionRuleTypeTest() {
        super(
                DeploymentProtectionRuleType.class,
                DeploymentProtectionRuleType::of,
                DeploymentProtectionRuleType::value,
                "unknown-value",
                DeploymentProtectionRuleType.UNRECOGNIZED);
    }
}
