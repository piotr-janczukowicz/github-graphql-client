package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubBranchProtectionRuleSelector {

    boolean allowsDeletions();

    boolean allowsForcePushes();

    boolean blocksCreations();

    <R extends @Nullable Object> Connection<R> branchProtectionRuleConflicts(
            Paging paging, Function<GitHubBranchProtectionRuleConflictSelector, R> selection);

    <R extends @Nullable Object> Connection<R> bypassForcePushAllowances(
            Paging paging, Function<GitHubBypassForcePushAllowanceSelector, R> selection);

    <R extends @Nullable Object> Connection<R> bypassPullRequestAllowances(
            Paging paging, Function<GitHubBypassPullRequestAllowanceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    @Nullable Integer databaseId();

    boolean dismissesStaleReviews();

    String id();

    boolean isAdminEnforced();

    boolean lockAllowsFetchAndMerge();

    boolean lockBranch();

    <R extends @Nullable Object> Connection<R> matchingRefs(
            Paging paging,
            GitHubBranchProtectionRuleMatchingRefsFilter filter,
            Function<GitHubRefSelector, R> selection);

    <R extends @Nullable Object> Connection<R> matchingRefs(Paging paging, Function<GitHubRefSelector, R> selection);

    String pattern();

    <R extends @Nullable Object> Connection<R> pushAllowances(
            Paging paging, Function<GitHubPushAllowanceSelector, R> selection);

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);

    boolean requireLastPushApproval();

    @Nullable Integer requiredApprovingReviewCount();

    List<String> requiredDeploymentEnvironments();

    List<String> requiredStatusCheckContexts();

    <R extends @Nullable Object> List<R> requiredStatusChecks(
            Function<GitHubRequiredStatusCheckDescriptionSelector, R> selection);

    boolean requiresApprovingReviews();

    boolean requiresCodeOwnerReviews();

    boolean requiresCommitSignatures();

    boolean requiresConversationResolution();

    boolean requiresDeployments();

    boolean requiresLinearHistory();

    boolean requiresStatusChecks();

    boolean requiresStrictStatusChecks();

    boolean restrictsPushes();

    boolean restrictsReviewDismissals();

    <R extends @Nullable Object> Connection<R> reviewDismissalAllowances(
            Paging paging, Function<GitHubReviewDismissalAllowanceSelector, R> selection);
}
