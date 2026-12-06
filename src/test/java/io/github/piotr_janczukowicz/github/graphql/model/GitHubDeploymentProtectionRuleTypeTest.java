package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDeploymentProtectionRuleTypeTest extends AbstractOpenStringEnumTest<GitHubDeploymentProtectionRuleType> {

    GitHubDeploymentProtectionRuleTypeTest() {
        super(
                GitHubDeploymentProtectionRuleType.class,
                GitHubDeploymentProtectionRuleType::of,
                GitHubDeploymentProtectionRuleType::value,
                "unknown-value",
                GitHubDeploymentProtectionRuleType.UNRECOGNIZED);
    }
}
