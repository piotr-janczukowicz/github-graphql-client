package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubPullRequestParametersInputBuilder {

    private List<GitHubPullRequestAllowedMergeMethods> allowedMergeMethods;
    private Boolean dismissStaleReviewsOnPush;
    private GitHubDismissalRestrictionInput dismissalRestriction;
    private Boolean requireCodeOwnerReview;
    private Boolean requireExtraApprovalForUnattributedChanges;
    private Boolean requireLastPushApproval;
    private Integer requiredApprovingReviewCount;
    private Boolean requiredReviewThreadResolution;
    private List<GitHubRequiredReviewerConfigurationInput> requiredReviewers;

    private GitHubPullRequestParametersInputBuilder() {}

    public static GitHubPullRequestParametersInputBuilder builder() {
        return new GitHubPullRequestParametersInputBuilder();
    }

    public static GitHubPullRequestParametersInputBuilder builder(final GitHubPullRequestParametersInput from) {
        return new GitHubPullRequestParametersInputBuilder()
                .allowedMergeMethods(from.allowedMergeMethods())
                .dismissStaleReviewsOnPush(from.dismissStaleReviewsOnPush())
                .dismissalRestriction(from.dismissalRestriction())
                .requireCodeOwnerReview(from.requireCodeOwnerReview())
                .requireExtraApprovalForUnattributedChanges(from.requireExtraApprovalForUnattributedChanges())
                .requireLastPushApproval(from.requireLastPushApproval())
                .requiredApprovingReviewCount(from.requiredApprovingReviewCount())
                .requiredReviewThreadResolution(from.requiredReviewThreadResolution())
                .requiredReviewers(from.requiredReviewers());
    }

    public GitHubPullRequestParametersInputBuilder allowedMergeMethods(final List<GitHubPullRequestAllowedMergeMethods> allowedMergeMethods) {
        this.allowedMergeMethods = allowedMergeMethods;
        return this;
    }

    public GitHubPullRequestParametersInputBuilder dismissStaleReviewsOnPush(final Boolean dismissStaleReviewsOnPush) {
        this.dismissStaleReviewsOnPush = dismissStaleReviewsOnPush;
        return this;
    }

    public GitHubPullRequestParametersInputBuilder dismissalRestriction(final GitHubDismissalRestrictionInput dismissalRestriction) {
        this.dismissalRestriction = dismissalRestriction;
        return this;
    }

    public GitHubPullRequestParametersInputBuilder requireCodeOwnerReview(final Boolean requireCodeOwnerReview) {
        this.requireCodeOwnerReview = requireCodeOwnerReview;
        return this;
    }

    public GitHubPullRequestParametersInputBuilder requireExtraApprovalForUnattributedChanges(final Boolean requireExtraApprovalForUnattributedChanges) {
        this.requireExtraApprovalForUnattributedChanges = requireExtraApprovalForUnattributedChanges;
        return this;
    }

    public GitHubPullRequestParametersInputBuilder requireLastPushApproval(final Boolean requireLastPushApproval) {
        this.requireLastPushApproval = requireLastPushApproval;
        return this;
    }

    public GitHubPullRequestParametersInputBuilder requiredApprovingReviewCount(final Integer requiredApprovingReviewCount) {
        this.requiredApprovingReviewCount = requiredApprovingReviewCount;
        return this;
    }

    public GitHubPullRequestParametersInputBuilder requiredReviewThreadResolution(final Boolean requiredReviewThreadResolution) {
        this.requiredReviewThreadResolution = requiredReviewThreadResolution;
        return this;
    }

    public GitHubPullRequestParametersInputBuilder requiredReviewers(final List<GitHubRequiredReviewerConfigurationInput> requiredReviewers) {
        this.requiredReviewers = requiredReviewers;
        return this;
    }

    public GitHubPullRequestParametersInput build() {
        return new GitHubPullRequestParametersInput(allowedMergeMethods, dismissStaleReviewsOnPush, dismissalRestriction, requireCodeOwnerReview, requireExtraApprovalForUnattributedChanges, requireLastPushApproval, requiredApprovingReviewCount, requiredReviewThreadResolution, requiredReviewers);
    }
}
