package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"repositoryName\":\"x\"" + ","
                    + "\"repositoryResourcePath\":\"x\"" + "," + "\"repositoryUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.repositoryName());
        values.add(selector.repositoryResourcePath());
        values.add(selector.repositoryUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelectorImpl::new,
                GitHubOrgRestoreMemberMembershipRepositoryAuditEntryDataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, "x", "x", "x");
    }
}
