package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrPullRequestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUnmarkIssueAsDuplicatePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUnmarkIssueAsDuplicatePayloadSelectorImpl implements GitHubUnmarkIssueAsDuplicatePayloadSelector {

    private final Cursor cursor;

    GitHubUnmarkIssueAsDuplicatePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R duplicate(
            final Function<GitHubIssueOrPullRequestSelector, R> selection) {
        return cursor.object("duplicate", child -> selection.apply(new GitHubIssueOrPullRequestSelectorImpl(child)));
    }
}
