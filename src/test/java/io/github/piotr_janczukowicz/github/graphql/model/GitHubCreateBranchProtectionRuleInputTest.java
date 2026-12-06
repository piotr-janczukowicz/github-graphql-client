package io.github.piotr_janczukowicz.github.graphql.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateBranchProtectionRuleInputTest {

    @Test
    void constructor_shouldRefuseNull_whenPatternIsNull() {
        final GitHubCreateBranchProtectionRuleInputBuilder builder =
                GitHubCreateBranchProtectionRuleInputBuilder.builder(
                                ModelCatalogFixtures.createBranchProtectionRuleInput())
                        .pattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pattern");
    }

    @Test
    void constructor_shouldRefuseNull_whenRepositoryIdIsNull() {
        final GitHubCreateBranchProtectionRuleInputBuilder builder =
                GitHubCreateBranchProtectionRuleInputBuilder.builder(
                                ModelCatalogFixtures.createBranchProtectionRuleInput())
                        .repositoryId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryId");
    }

    @Test
    void toVariable_shouldContainOnlyTheRequiredFields_whenNothingElseIsSet() {
        final GitHubCreateBranchProtectionRuleInput input = GitHubCreateBranchProtectionRuleInputBuilder.builder()
                .pattern("x")
                .repositoryId("x")
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable).containsExactly(entry("pattern", "x"), entry("repositoryId", "x"));
    }

    @Test
    void toVariable_shouldContainEveryField_whenAllAreSet() {
        final GitHubCreateBranchProtectionRuleInput input = GitHubCreateBranchProtectionRuleInputBuilder.builder()
                .allowsDeletions(true)
                .allowsForcePushes(true)
                .blocksCreations(true)
                .bypassForcePushActorIds(List.of("x"))
                .bypassPullRequestActorIds(List.of("x"))
                .clientMutationId("x")
                .dismissesStaleReviews(true)
                .isAdminEnforced(true)
                .lockAllowsFetchAndMerge(true)
                .lockBranch(true)
                .pattern("x")
                .pushActorIds(List.of("x"))
                .repositoryId("x")
                .requireLastPushApproval(true)
                .requiredApprovingReviewCount(1)
                .requiredDeploymentEnvironments(List.of("x"))
                .requiredStatusCheckContexts(List.of("x"))
                .requiredStatusChecks(List.of(GitHubRequiredStatusCheckInputBuilder.builder()
                        .context("x")
                        .build()))
                .requiresApprovingReviews(true)
                .requiresCodeOwnerReviews(true)
                .requiresCommitSignatures(true)
                .requiresConversationResolution(true)
                .requiresDeployments(true)
                .requiresLinearHistory(true)
                .requiresStatusChecks(true)
                .requiresStrictStatusChecks(true)
                .restrictsPushes(true)
                .restrictsReviewDismissals(true)
                .reviewDismissalActorIds(List.of("x"))
                .build();

        final Map<String, @Nullable Object> variable = input.toVariable();

        assertThat(variable)
                .containsExactly(
                        entry("allowsDeletions", true),
                        entry("allowsForcePushes", true),
                        entry("blocksCreations", true),
                        entry("bypassForcePushActorIds", List.of("x")),
                        entry("bypassPullRequestActorIds", List.of("x")),
                        entry("clientMutationId", "x"),
                        entry("dismissesStaleReviews", true),
                        entry("isAdminEnforced", true),
                        entry("lockAllowsFetchAndMerge", true),
                        entry("lockBranch", true),
                        entry("pattern", "x"),
                        entry("pushActorIds", List.of("x")),
                        entry("repositoryId", "x"),
                        entry("requireLastPushApproval", true),
                        entry("requiredApprovingReviewCount", 1),
                        entry("requiredDeploymentEnvironments", List.of("x")),
                        entry("requiredStatusCheckContexts", List.of("x")),
                        entry("requiredStatusChecks", List.of(Map.ofEntries(entry("context", "x")))),
                        entry("requiresApprovingReviews", true),
                        entry("requiresCodeOwnerReviews", true),
                        entry("requiresCommitSignatures", true),
                        entry("requiresConversationResolution", true),
                        entry("requiresDeployments", true),
                        entry("requiresLinearHistory", true),
                        entry("requiresStatusChecks", true),
                        entry("requiresStrictStatusChecks", true),
                        entry("restrictsPushes", true),
                        entry("restrictsReviewDismissals", true),
                        entry("reviewDismissalActorIds", List.of("x")));
    }
}
