package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPullRequestReviewThreadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnresolveReviewThreadPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUnresolveReviewThreadPayloadSelectorImpl implements GitHubUnresolveReviewThreadPayloadSelector {

    private final Cursor cursor;

    GitHubUnresolveReviewThreadPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R thread(
            final Function<GitHubPullRequestReviewThreadSelector, R> selection) {
        return cursor.object("thread", child -> selection.apply(new GitHubPullRequestReviewThreadSelectorImpl(child)));
    }
}
