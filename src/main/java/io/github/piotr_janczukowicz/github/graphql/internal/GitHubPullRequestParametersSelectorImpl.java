package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDismissalRestrictionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestAllowedMergeMethods;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestParametersSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequiredReviewerConfigurationSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPullRequestParametersSelectorImpl implements GitHubPullRequestParametersSelector {

    private final Cursor cursor;

    GitHubPullRequestParametersSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<GitHubPullRequestAllowedMergeMethods> allowedMergeMethods() {
        return cursor.scalarList(
                "allowedMergeMethods",
                LeafType.ofEnum(GitHubPullRequestAllowedMergeMethods::of, GitHubPullRequestAllowedMergeMethods.MERGE));
    }

    @Override
    public boolean dismissStaleReviewsOnPush() {
        return cursor.requiredScalar("dismissStaleReviewsOnPush", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R dismissalRestriction(
            final Function<GitHubDismissalRestrictionSelector, R> selection) {
        return cursor.object(
                "dismissalRestriction", child -> selection.apply(new GitHubDismissalRestrictionSelectorImpl(child)));
    }

    @Override
    public boolean requireCodeOwnerReview() {
        return cursor.requiredScalar("requireCodeOwnerReview", LeafType.BOOLEAN);
    }

    @Override
    public boolean requireExtraApprovalForUnattributedChanges() {
        return cursor.requiredScalar("requireExtraApprovalForUnattributedChanges", LeafType.BOOLEAN);
    }

    @Override
    public boolean requireLastPushApproval() {
        return cursor.requiredScalar("requireLastPushApproval", LeafType.BOOLEAN);
    }

    @Override
    public int requiredApprovingReviewCount() {
        return cursor.requiredScalar("requiredApprovingReviewCount", LeafType.INT);
    }

    @Override
    public boolean requiredReviewThreadResolution() {
        return cursor.requiredScalar("requiredReviewThreadResolution", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> List<R> requiredReviewers(
            final Function<GitHubRequiredReviewerConfigurationSelector, R> selection) {
        return cursor.list(
                "requiredReviewers",
                child -> selection.apply(new GitHubRequiredReviewerConfigurationSelectorImpl(child)));
    }
}
