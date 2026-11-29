package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class OrgRemoveBillingManagerAuditEntryReasonTest
        extends AbstractOpenStringEnumTest<OrgRemoveBillingManagerAuditEntryReason> {

    OrgRemoveBillingManagerAuditEntryReasonTest() {
        super(
                OrgRemoveBillingManagerAuditEntryReason.class,
                OrgRemoveBillingManagerAuditEntryReason::of,
                OrgRemoveBillingManagerAuditEntryReason::value,
                "unknown-value",
                OrgRemoveBillingManagerAuditEntryReason.UNRECOGNIZED);
    }
}
