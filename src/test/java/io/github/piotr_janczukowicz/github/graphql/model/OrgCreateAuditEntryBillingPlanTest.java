package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgCreateAuditEntryBillingPlanTest extends AbstractOpenStringEnumTest<OrgCreateAuditEntryBillingPlan> {

    OrgCreateAuditEntryBillingPlanTest() {
        super(
                OrgCreateAuditEntryBillingPlan.class,
                OrgCreateAuditEntryBillingPlan::of,
                OrgCreateAuditEntryBillingPlan::value,
                "unknown-value",
                OrgCreateAuditEntryBillingPlan.UNRECOGNIZED);
    }
}
