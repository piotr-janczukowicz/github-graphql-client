package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.MembersCanDeleteReposClearAuditEntrySelector;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class OrganizationAuditEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"enterpriseResourcePath\":\"x\"" + ","
            + "\"__typename\":\"MembersCanDeleteReposClearAuditEntry\"" + "}";

    private static List<Object> readWithArguments(final OrganizationAuditEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                MembersCanDeleteReposClearAuditEntrySelector.class,
                MembersCanDeleteReposClearAuditEntrySelector::enterpriseResourcePath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final OrganizationAuditEntrySelectorImpl selector = SelectorReads.mapped(
                RESPONSE,
                OrganizationAuditEntrySelectorImpl::new,
                OrganizationAuditEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
