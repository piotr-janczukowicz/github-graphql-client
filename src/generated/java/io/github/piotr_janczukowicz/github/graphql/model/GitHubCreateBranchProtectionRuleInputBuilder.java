package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateBranchProtectionRuleInputBuilder {

    private Boolean allowsDeletions;
    private Boolean allowsForcePushes;
    private Boolean blocksCreations;
    private List<String> bypassForcePushActorIds;
    private List<String> bypassPullRequestActorIds;
    private String clientMutationId;
    private Boolean dismissesStaleReviews;
    private Boolean isAdminEnforced;
    private Boolean lockAllowsFetchAndMerge;
    private Boolean lockBranch;
    private String pattern;
    private List<String> pushActorIds;
    private String repositoryId;
    private Boolean requireLastPushApproval;
    private Integer requiredApprovingReviewCount;
    private List<String> requiredDeploymentEnvironments;
    private List<String> requiredStatusCheckContexts;
    private List<GitHubRequiredStatusCheckInput> requiredStatusChecks;
    private Boolean requiresApprovingReviews;
    private Boolean requiresCodeOwnerReviews;
    private Boolean requiresCommitSignatures;
    private Boolean requiresConversationResolution;
    private Boolean requiresDeployments;
    private Boolean requiresLinearHistory;
    private Boolean requiresStatusChecks;
    private Boolean requiresStrictStatusChecks;
    private Boolean restrictsPushes;
    private Boolean restrictsReviewDismissals;
    private List<String> reviewDismissalActorIds;

    private GitHubCreateBranchProtectionRuleInputBuilder() {}

    public static GitHubCreateBranchProtectionRuleInputBuilder builder() {
        return new GitHubCreateBranchProtectionRuleInputBuilder();
    }

    public static GitHubCreateBranchProtectionRuleInputBuilder builder(final GitHubCreateBranchProtectionRuleInput from) {
        return new GitHubCreateBranchProtectionRuleInputBuilder()
                .allowsDeletions(from.allowsDeletions())
                .allowsForcePushes(from.allowsForcePushes())
                .blocksCreations(from.blocksCreations())
                .bypassForcePushActorIds(from.bypassForcePushActorIds())
                .bypassPullRequestActorIds(from.bypassPullRequestActorIds())
                .clientMutationId(from.clientMutationId())
                .dismissesStaleReviews(from.dismissesStaleReviews())
                .isAdminEnforced(from.isAdminEnforced())
                .lockAllowsFetchAndMerge(from.lockAllowsFetchAndMerge())
                .lockBranch(from.lockBranch())
                .pattern(from.pattern())
                .pushActorIds(from.pushActorIds())
                .repositoryId(from.repositoryId())
                .requireLastPushApproval(from.requireLastPushApproval())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requiredDeploymentEnvironments(from.requiredDeploymentEnvironments())
                .requiredStatusCheckContexts(from.requiredStatusCheckContexts())
                .requiredStatusChecks(from.requiredStatusChecks())
                .requiresApprovingReviews(from.requiresApprovingReviews())
                .requiresCodeOwnerReviews(from.requiresCodeOwnerReviews())
                .requiresCommitSignatures(from.requiresCommitSignatures())
                .requiresConversationResolution(from.requiresConversationResolution())
                .requiresDeployments(from.requiresDeployments())
                .requiresLinearHistory(from.requiresLinearHistory())
                .requiresStatusChecks(from.requiresStatusChecks())
                .requiresStrictStatusChecks(from.requiresStrictStatusChecks())
                .restrictsPushes(from.restrictsPushes())
                .restrictsReviewDismissals(from.restrictsReviewDismissals())
                .reviewDismissalActorIds(from.reviewDismissalActorIds());
    }

    public GitHubCreateBranchProtectionRuleInputBuilder allowsDeletions(final Boolean allowsDeletions) {
        this.allowsDeletions = allowsDeletions;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder allowsForcePushes(final Boolean allowsForcePushes) {
        this.allowsForcePushes = allowsForcePushes;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder blocksCreations(final Boolean blocksCreations) {
        this.blocksCreations = blocksCreations;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder bypassForcePushActorIds(final List<String> bypassForcePushActorIds) {
        this.bypassForcePushActorIds = bypassForcePushActorIds;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder bypassPullRequestActorIds(final List<String> bypassPullRequestActorIds) {
        this.bypassPullRequestActorIds = bypassPullRequestActorIds;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder dismissesStaleReviews(final Boolean dismissesStaleReviews) {
        this.dismissesStaleReviews = dismissesStaleReviews;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder isAdminEnforced(final Boolean isAdminEnforced) {
        this.isAdminEnforced = isAdminEnforced;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder lockAllowsFetchAndMerge(final Boolean lockAllowsFetchAndMerge) {
        this.lockAllowsFetchAndMerge = lockAllowsFetchAndMerge;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder lockBranch(final Boolean lockBranch) {
        this.lockBranch = lockBranch;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder pushActorIds(final List<String> pushActorIds) {
        this.pushActorIds = pushActorIds;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requireLastPushApproval(final Boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiredApprovingReviewCount(final Integer requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiredDeploymentEnvironments(final List<String> requiredDeploymentEnvironments) {
        this.requiredDeploymentEnvironments = requiredDeploymentEnvironments;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiredStatusCheckContexts(final List<String> requiredStatusCheckContexts) {
        this.requiredStatusCheckContexts = requiredStatusCheckContexts;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiredStatusChecks(final List<GitHubRequiredStatusCheckInput> requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiresApprovingReviews(final Boolean requiresApprovingReviews) {
        this.requiresApprovingReviews = requiresApprovingReviews;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiresCodeOwnerReviews(final Boolean requiresCodeOwnerReviews) {
        this.requiresCodeOwnerReviews = requiresCodeOwnerReviews;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiresCommitSignatures(final Boolean requiresCommitSignatures) {
        this.requiresCommitSignatures = requiresCommitSignatures;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiresConversationResolution(final Boolean requiresConversationResolution) {
        this.requiresConversationResolution = requiresConversationResolution;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiresDeployments(final Boolean requiresDeployments) {
        this.requiresDeployments = requiresDeployments;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiresLinearHistory(final Boolean requiresLinearHistory) {
        this.requiresLinearHistory = requiresLinearHistory;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiresStatusChecks(final Boolean requiresStatusChecks) {
        this.requiresStatusChecks = requiresStatusChecks;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder requiresStrictStatusChecks(final Boolean requiresStrictStatusChecks) {
        this.requiresStrictStatusChecks = requiresStrictStatusChecks;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder restrictsPushes(final Boolean restrictsPushes) {
        this.restrictsPushes = restrictsPushes;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder restrictsReviewDismissals(final Boolean restrictsReviewDismissals) {
        this.restrictsReviewDismissals = restrictsReviewDismissals;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInputBuilder reviewDismissalActorIds(final List<String> reviewDismissalActorIds) {
        this.reviewDismissalActorIds = reviewDismissalActorIds;
        return this;
    }

    public GitHubCreateBranchProtectionRuleInput build() {
        return new GitHubCreateBranchProtectionRuleInput(allowsDeletions, allowsForcePushes, blocksCreations, bypassForcePushActorIds, bypassPullRequestActorIds, clientMutationId, dismissesStaleReviews, isAdminEnforced, lockAllowsFetchAndMerge, lockBranch, pattern, pushActorIds, repositoryId, requireLastPushApproval, requiredApprovingReviewCount, requiredDeploymentEnvironments, requiredStatusCheckContexts, requiredStatusChecks, requiresApprovingReviews, requiresCodeOwnerReviews, requiresCommitSignatures, requiresConversationResolution, requiresDeployments, requiresLinearHistory, requiresStatusChecks, requiresStrictStatusChecks, restrictsPushes, restrictsReviewDismissals, reviewDismissalActorIds);
    }
}
