package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgCreateAuditEntryBillingPlanTest
        extends AbstractOpenStringEnumTest<GitHubOrgCreateAuditEntryBillingPlan> {

    GitHubOrgCreateAuditEntryBillingPlanTest() {
        super(
                GitHubOrgCreateAuditEntryBillingPlan.class,
                GitHubOrgCreateAuditEntryBillingPlan::of,
                GitHubOrgCreateAuditEntryBillingPlan::value,
                "unknown-value",
                GitHubOrgCreateAuditEntryBillingPlan.UNRECOGNIZED);
    }
}
