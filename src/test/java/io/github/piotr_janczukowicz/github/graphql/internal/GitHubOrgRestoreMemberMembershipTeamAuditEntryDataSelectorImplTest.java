package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelectorImplTest {

    private static final String RESPONSE = "{" + "\"team\":{\"avatarUrl\": \"x\"}" + "," + "\"teamName\":\"x\"" + ","
            + "\"teamResourcePath\":\"x\"" + "," + "\"teamUrl\":\"x\"" + "}";

    private static List<Object> readWithArguments(
            final GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.team(GitHubTeamSelector::avatarUrl));
        values.add(selector.teamName());
        values.add(selector.teamResourcePath());
        values.add(selector.teamUrl());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelectorImpl::new,
                GitHubOrgRestoreMemberMembershipTeamAuditEntryDataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", "x");
    }
}
