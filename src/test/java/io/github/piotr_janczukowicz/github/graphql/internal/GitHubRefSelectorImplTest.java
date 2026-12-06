package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubComparisonSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGitObjectSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLockReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefAssociatedPullRequestsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefRulesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefUpdateRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRefSelectorImplTest {

    private static final String RESPONSE = "{"
            + "\"associatedPullRequests\":{\"nodes\": [{\"activeLockReason\": \"OFF_TOPIC\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"branchProtectionRule\":{\"allowsDeletions\": true}" + "," + "\"compare\":{\"aheadBy\": 1}" + ","
            + "\"id\":\"x\"" + "," + "\"name\":\"x\"" + "," + "\"prefix\":\"x\"" + ","
            + "\"refUpdateRule\":{\"allowsDeletions\": true}" + "," + "\"repository\":{\"allowUpdateBranch\": true}"
            + ","
            + "\"rules\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"target\":{\"abbreviatedOid\": \"x\"}" + "}";

    private static List<Object> readWithArguments(final GitHubRefSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.associatedPullRequests(
                Paging.first(1),
                GitHubRefAssociatedPullRequestsFilterBuilder.builder()
                        .baseRefName("x")
                        .headRefName("x")
                        .labels(List.of("x"))
                        .orderBy(GitHubIssueOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubIssueOrderField.COMMENTS)
                                .build())
                        .states(List.of(GitHubPullRequestState.CLOSED))
                        .build(),
                GitHubPullRequestSelector::activeLockReason));
        values.add(selector.branchProtectionRule(GitHubBranchProtectionRuleSelector::allowsDeletions));
        values.add(selector.compare("x", GitHubComparisonSelector::aheadBy));
        values.add(selector.id());
        values.add(selector.name());
        values.add(selector.prefix());
        values.add(selector.refUpdateRule(GitHubRefUpdateRuleSelector::allowsDeletions));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.rules(
                Paging.first(1),
                GitHubRefRulesFilterBuilder.builder()
                        .orderBy(GitHubRepositoryRuleOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubRepositoryRuleOrderField.CREATED_AT)
                                .build())
                        .build(),
                GitHubRepositoryRuleSelector::id));
        values.add(selector.target(GitHubGitObjectSelector::abbreviatedOid));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubRefSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.associatedPullRequests(Paging.first(1), GitHubPullRequestSelector::activeLockReason));
        values.add(selector.rules(Paging.first(1), GitHubRepositoryRuleSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubRefSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubRefSelectorImpl::new, GitHubRefSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        true,
                        1,
                        "x",
                        "x",
                        "x",
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        "x");
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubRefSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE, GitHubRefSelectorImpl::new, GitHubRefSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(
                        new Connection<>(List.of(GitHubLockReason.OFF_TOPIC), false, null),
                        new Connection<>(List.of("x"), false, null));
    }
}
