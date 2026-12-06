package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCopilotCodeReviewRequestReason;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRequestCopilotCodeReviewPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReviewRequestSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRequestCopilotCodeReviewPayloadSelectorImpl implements GitHubRequestCopilotCodeReviewPayloadSelector {

    private final Cursor cursor;

    GitHubRequestCopilotCodeReviewPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubCopilotCodeReviewRequestReason failureReason() {
        return cursor.scalar(
                "failureReason",
                LeafType.ofEnum(
                        GitHubCopilotCodeReviewRequestReason::of,
                        GitHubCopilotCodeReviewRequestReason.ACTOR_INELIGIBLE));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pullRequest(
            final Function<GitHubPullRequestSelector, R> selection) {
        return cursor.object("pullRequest", child -> selection.apply(new GitHubPullRequestSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R reviewRequest(
            final Function<GitHubReviewRequestSelector, R> selection) {
        return cursor.object("reviewRequest", child -> selection.apply(new GitHubReviewRequestSelectorImpl(child)));
    }

    @Override
    public @Nullable Boolean success() {
        return cursor.scalar("success", LeafType.BOOLEAN);
    }
}
