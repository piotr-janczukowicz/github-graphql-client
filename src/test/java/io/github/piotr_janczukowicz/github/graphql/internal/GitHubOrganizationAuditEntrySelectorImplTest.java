package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubMembersCanDeleteReposClearAuditEntrySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationAuditEntrySelectorImplTest {

    private static final String RESPONSE = "{" + "\"enterpriseResourcePath\":\"x\"" + ","
            + "\"__typename\":\"MembersCanDeleteReposClearAuditEntry\"" + "}";

    private static List<Object> readWithArguments(final GitHubOrganizationAuditEntrySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.on(
                GitHubMembersCanDeleteReposClearAuditEntrySelector.class,
                GitHubMembersCanDeleteReposClearAuditEntrySelector::enterpriseResourcePath));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrganizationAuditEntrySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrganizationAuditEntrySelectorImpl::new,
                GitHubOrganizationAuditEntrySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x");
    }
}
