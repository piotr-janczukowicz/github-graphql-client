package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleMatchingRefsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBranchProtectionRuleSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBypassForcePushAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubBypassPullRequestAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPushAllowanceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredStatusCheckDescriptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewDismissalAllowanceSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBranchProtectionRuleSelectorImplTest {

    private static final String RESPONSE = "{" + "\"allowsDeletions\":true" + "," + "\"allowsForcePushes\":true" + ","
            + "\"blocksCreations\":true" + ","
            + "\"branchProtectionRuleConflicts\":{\"nodes\": [{\"branchProtectionRule\": {\"allowsDeletions\": true}}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"bypassForcePushAllowances\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + ","
            + "\"bypassPullRequestAllowances\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"creator\":{\"avatarUrl\": \"x\"}" + "," + "\"databaseId\":1" + ","
            + "\"dismissesStaleReviews\":true" + "," + "\"id\":\"x\"" + "," + "\"isAdminEnforced\":true" + ","
            + "\"lockAllowsFetchAndMerge\":true" + "," + "\"lockBranch\":true" + ","
            + "\"matchingRefs\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"pattern\":\"x\"" + ","
            + "\"pushAllowances\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"repository\":{\"allowUpdateBranch\": true}" + "," + "\"requireLastPushApproval\":true" + ","
            + "\"requiredApprovingReviewCount\":1" + "," + "\"requiredDeploymentEnvironments\":[\"x\"]" + ","
            + "\"requiredStatusCheckContexts\":[\"x\"]" + "," + "\"requiredStatusChecks\":[{\"context\": \"x\"}]" + ","
            + "\"requiresApprovingReviews\":true" + "," + "\"requiresCodeOwnerReviews\":true" + ","
            + "\"requiresCommitSignatures\":true" + "," + "\"requiresConversationResolution\":true" + ","
            + "\"requiresDeployments\":true" + "," + "\"requiresLinearHistory\":true" + ","
            + "\"requiresStatusChecks\":true" + "," + "\"requiresStrictStatusChecks\":true" + ","
            + "\"restrictsPushes\":true" + "," + "\"restrictsReviewDismissals\":true" + ","
            + "\"reviewDismissalAllowances\":{\"nodes\": [{\"id\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "}";

    private static List<Object> readWithArguments(final GitHubBranchProtectionRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.allowsDeletions());
        values.add(selector.allowsForcePushes());
        values.add(selector.blocksCreations());
        values.add(selector.branchProtectionRuleConflicts(
                Paging.first(1),
                child -> child.branchProtectionRule(GitHubBranchProtectionRuleSelector::allowsDeletions)));
        values.add(selector.bypassForcePushAllowances(Paging.first(1), GitHubBypassForcePushAllowanceSelector::id));
        values.add(selector.bypassPullRequestAllowances(Paging.first(1), GitHubBypassPullRequestAllowanceSelector::id));
        values.add(selector.creator(GitHubActorSelector::avatarUrl));
        values.add(selector.databaseId());
        values.add(selector.dismissesStaleReviews());
        values.add(selector.id());
        values.add(selector.isAdminEnforced());
        values.add(selector.lockAllowsFetchAndMerge());
        values.add(selector.lockBranch());
        values.add(selector.matchingRefs(
                Paging.first(1),
                GitHubBranchProtectionRuleMatchingRefsFilterBuilder.builder()
                        .query("x")
                        .build(),
                GitHubRefSelector::id));
        values.add(selector.pattern());
        values.add(selector.pushAllowances(Paging.first(1), GitHubPushAllowanceSelector::id));
        values.add(selector.repository(GitHubRepositorySelector::allowUpdateBranch));
        values.add(selector.requireLastPushApproval());
        values.add(selector.requiredApprovingReviewCount());
        values.add(selector.requiredDeploymentEnvironments());
        values.add(selector.requiredStatusCheckContexts());
        values.add(selector.requiredStatusChecks(GitHubRequiredStatusCheckDescriptionSelector::context));
        values.add(selector.requiresApprovingReviews());
        values.add(selector.requiresCodeOwnerReviews());
        values.add(selector.requiresCommitSignatures());
        values.add(selector.requiresConversationResolution());
        values.add(selector.requiresDeployments());
        values.add(selector.requiresLinearHistory());
        values.add(selector.requiresStatusChecks());
        values.add(selector.requiresStrictStatusChecks());
        values.add(selector.restrictsPushes());
        values.add(selector.restrictsReviewDismissals());
        values.add(selector.reviewDismissalAllowances(Paging.first(1), GitHubReviewDismissalAllowanceSelector::id));
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubBranchProtectionRuleSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.matchingRefs(Paging.first(1), GitHubRefSelector::id));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubBranchProtectionRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubBranchProtectionRuleSelectorImpl::new,
                GitHubBranchProtectionRuleSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true,
                        true,
                        true,
                        new Connection<>(List.of(true), false, null),
                        new Connection<>(List.of("x"), false, null),
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        1,
                        true,
                        "x",
                        true,
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null),
                        "x",
                        new Connection<>(List.of("x"), false, null),
                        true,
                        true,
                        1,
                        List.of("x"),
                        List.of("x"),
                        List.of("x"),
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        true,
                        new Connection<>(List.of("x"), false, null));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubBranchProtectionRuleSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubBranchProtectionRuleSelectorImpl::new,
                GitHubBranchProtectionRuleSelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values).containsExactly(new Connection<>(List.of("x"), false, null));
    }
}
