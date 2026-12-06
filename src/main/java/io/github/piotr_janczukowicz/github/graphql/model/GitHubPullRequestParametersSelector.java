package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestParametersSelector {

    List<GitHubPullRequestAllowedMergeMethods> allowedMergeMethods();

    boolean dismissStaleReviewsOnPush();

    <R extends @Nullable Object> @Nullable R dismissalRestriction(
            Function<GitHubDismissalRestrictionSelector, R> selection);

    boolean requireCodeOwnerReview();

    boolean requireExtraApprovalForUnattributedChanges();

    boolean requireLastPushApproval();

    int requiredApprovingReviewCount();

    boolean requiredReviewThreadResolution();

    <R extends @Nullable Object> List<R> requiredReviewers(
            Function<GitHubRequiredReviewerConfigurationSelector, R> selection);
}
