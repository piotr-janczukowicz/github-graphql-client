package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubOrgRestoreMemberAuditEntryMembershipSelectorImplTest {

    private static final String RESPONSE = "{" + "\"organizationName\":\"x\"" + ","
            + "\"__typename\":\"OrgRestoreMemberMembershipOrganizationAuditEntryData\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubOrgRestoreMemberAuditEntryMembershipSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector.class,
                GitHubOrgRestoreMemberMembershipOrganizationAuditEntryDataSelector::organizationName));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrgRestoreMemberAuditEntryMembershipSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrgRestoreMemberAuditEntryMembershipSelectorImpl::new,
                GitHubOrgRestoreMemberAuditEntryMembershipSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
