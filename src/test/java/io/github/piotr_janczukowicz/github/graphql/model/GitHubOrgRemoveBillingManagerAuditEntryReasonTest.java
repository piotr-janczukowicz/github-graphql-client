package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrgRemoveBillingManagerAuditEntryReasonTest
        extends AbstractOpenStringEnumTest<GitHubOrgRemoveBillingManagerAuditEntryReason> {

    GitHubOrgRemoveBillingManagerAuditEntryReasonTest() {
        super(
                GitHubOrgRemoveBillingManagerAuditEntryReason.class,
                GitHubOrgRemoveBillingManagerAuditEntryReason::of,
                GitHubOrgRemoveBillingManagerAuditEntryReason::value,
                "unknown-value",
                GitHubOrgRemoveBillingManagerAuditEntryReason.UNRECOGNIZED);
    }
}
