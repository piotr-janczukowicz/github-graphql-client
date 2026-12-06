package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateBranchProtectionRuleInputBuilder {

    private Boolean allowsDeletions;
    private Boolean allowsForcePushes;
    private Boolean blocksCreations;
    private String branchProtectionRuleId;
    private List<String> bypassForcePushActorIds;
    private List<String> bypassPullRequestActorIds;
    private String clientMutationId;
    private Boolean dismissesStaleReviews;
    private Boolean isAdminEnforced;
    private Boolean lockAllowsFetchAndMerge;
    private Boolean lockBranch;
    private String pattern;
    private List<String> pushActorIds;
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

    private GitHubUpdateBranchProtectionRuleInputBuilder() {}

    public static GitHubUpdateBranchProtectionRuleInputBuilder builder() {
        return new GitHubUpdateBranchProtectionRuleInputBuilder();
    }

    public static GitHubUpdateBranchProtectionRuleInputBuilder builder(final GitHubUpdateBranchProtectionRuleInput from) {
        return new GitHubUpdateBranchProtectionRuleInputBuilder()
                .allowsDeletions(from.allowsDeletions())
                .allowsForcePushes(from.allowsForcePushes())
                .blocksCreations(from.blocksCreations())
                .branchProtectionRuleId(from.branchProtectionRuleId())
                .bypassForcePushActorIds(from.bypassForcePushActorIds())
                .bypassPullRequestActorIds(from.bypassPullRequestActorIds())
                .clientMutationId(from.clientMutationId())
                .dismissesStaleReviews(from.dismissesStaleReviews())
                .isAdminEnforced(from.isAdminEnforced())
                .lockAllowsFetchAndMerge(from.lockAllowsFetchAndMerge())
                .lockBranch(from.lockBranch())
                .pattern(from.pattern())
                .pushActorIds(from.pushActorIds())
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

    public GitHubUpdateBranchProtectionRuleInputBuilder allowsDeletions(final Boolean allowsDeletions) {
        this.allowsDeletions = allowsDeletions;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder allowsForcePushes(final Boolean allowsForcePushes) {
        this.allowsForcePushes = allowsForcePushes;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder blocksCreations(final Boolean blocksCreations) {
        this.blocksCreations = blocksCreations;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder branchProtectionRuleId(final String branchProtectionRuleId) {
        this.branchProtectionRuleId = branchProtectionRuleId;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder bypassForcePushActorIds(final List<String> bypassForcePushActorIds) {
        this.bypassForcePushActorIds = bypassForcePushActorIds;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder bypassPullRequestActorIds(final List<String> bypassPullRequestActorIds) {
        this.bypassPullRequestActorIds = bypassPullRequestActorIds;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder dismissesStaleReviews(final Boolean dismissesStaleReviews) {
        this.dismissesStaleReviews = dismissesStaleReviews;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder isAdminEnforced(final Boolean isAdminEnforced) {
        this.isAdminEnforced = isAdminEnforced;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder lockAllowsFetchAndMerge(final Boolean lockAllowsFetchAndMerge) {
        this.lockAllowsFetchAndMerge = lockAllowsFetchAndMerge;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder lockBranch(final Boolean lockBranch) {
        this.lockBranch = lockBranch;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder pattern(final String pattern) {
        this.pattern = pattern;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder pushActorIds(final List<String> pushActorIds) {
        this.pushActorIds = pushActorIds;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requireLastPushApproval(final Boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiredApprovingReviewCount(final Integer requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiredDeploymentEnvironments(final List<String> requiredDeploymentEnvironments) {
        this.requiredDeploymentEnvironments = requiredDeploymentEnvironments;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiredStatusCheckContexts(final List<String> requiredStatusCheckContexts) {
        this.requiredStatusCheckContexts = requiredStatusCheckContexts;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiredStatusChecks(final List<GitHubRequiredStatusCheckInput> requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiresApprovingReviews(final Boolean requiresApprovingReviews) {
        this.requiresApprovingReviews = requiresApprovingReviews;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiresCodeOwnerReviews(final Boolean requiresCodeOwnerReviews) {
        this.requiresCodeOwnerReviews = requiresCodeOwnerReviews;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiresCommitSignatures(final Boolean requiresCommitSignatures) {
        this.requiresCommitSignatures = requiresCommitSignatures;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiresConversationResolution(final Boolean requiresConversationResolution) {
        this.requiresConversationResolution = requiresConversationResolution;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiresDeployments(final Boolean requiresDeployments) {
        this.requiresDeployments = requiresDeployments;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiresLinearHistory(final Boolean requiresLinearHistory) {
        this.requiresLinearHistory = requiresLinearHistory;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiresStatusChecks(final Boolean requiresStatusChecks) {
        this.requiresStatusChecks = requiresStatusChecks;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder requiresStrictStatusChecks(final Boolean requiresStrictStatusChecks) {
        this.requiresStrictStatusChecks = requiresStrictStatusChecks;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder restrictsPushes(final Boolean restrictsPushes) {
        this.restrictsPushes = restrictsPushes;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder restrictsReviewDismissals(final Boolean restrictsReviewDismissals) {
        this.restrictsReviewDismissals = restrictsReviewDismissals;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInputBuilder reviewDismissalActorIds(final List<String> reviewDismissalActorIds) {
        this.reviewDismissalActorIds = reviewDismissalActorIds;
        return this;
    }

    public GitHubUpdateBranchProtectionRuleInput build() {
        return new GitHubUpdateBranchProtectionRuleInput(allowsDeletions, allowsForcePushes, blocksCreations, branchProtectionRuleId, bypassForcePushActorIds, bypassPullRequestActorIds, clientMutationId, dismissesStaleReviews, isAdminEnforced, lockAllowsFetchAndMerge, lockBranch, pattern, pushActorIds, requireLastPushApproval, requiredApprovingReviewCount, requiredDeploymentEnvironments, requiredStatusCheckContexts, requiredStatusChecks, requiresApprovingReviews, requiresCodeOwnerReviews, requiresCommitSignatures, requiresConversationResolution, requiresDeployments, requiresLinearHistory, requiresStatusChecks, requiresStrictStatusChecks, restrictsPushes, restrictsReviewDismissals, reviewDismissalActorIds);
    }
}
