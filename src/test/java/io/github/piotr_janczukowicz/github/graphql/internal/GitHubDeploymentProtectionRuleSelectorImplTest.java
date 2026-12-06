package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeploymentProtectionRuleType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTeamSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeploymentProtectionRuleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"databaseId\":1" + "," + "\"preventSelfReview\":true" + ","
            + "\"reviewers\":{\"nodes\": [{\"__typename\": \"Team\", \"avatarUrl\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"timeout\":1" + "," + "\"type\":\"BRANCH_POLICY\"" + "}";

    private static List<Object> readWithArguments(final GitHubDeploymentProtectionRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.databaseId());
        values.add(selector.preventSelfReview());
        values.add(selector.reviewers(
                Paging.first(1), child -> child.on(GitHubTeamSelector.class, GitHubTeamSelector::avatarUrl)));
        values.add(selector.timeout());
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubDeploymentProtectionRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubDeploymentProtectionRuleSelectorImpl::new,
                GitHubDeploymentProtectionRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        1,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        GitHubDeploymentProtectionRuleType.BRANCH_POLICY);
    }
}
