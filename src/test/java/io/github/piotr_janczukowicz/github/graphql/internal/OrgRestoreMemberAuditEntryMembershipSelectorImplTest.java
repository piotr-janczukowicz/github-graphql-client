package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.OrgRestoreMemberMembershipOrganizationAuditEntryDataSelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class OrgRestoreMemberAuditEntryMembershipSelectorImplTest {

    private static final String RESPONSE = "{" + "\"organizationName\":\"x\"" + ","
            + "\"__typename\":\"OrgRestoreMemberMembershipOrganizationAuditEntryData\"" + "}";

    private static List<Object> readWithArguments(final OrgRestoreMemberAuditEntryMembershipSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                OrgRestoreMemberMembershipOrganizationAuditEntryDataSelector.class,
                OrgRestoreMemberMembershipOrganizationAuditEntryDataSelector::organizationName));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final OrgRestoreMemberAuditEntryMembershipSelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                OrgRestoreMemberAuditEntryMembershipSelectorImpl::new,
                OrgRestoreMemberAuditEntryMembershipSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
