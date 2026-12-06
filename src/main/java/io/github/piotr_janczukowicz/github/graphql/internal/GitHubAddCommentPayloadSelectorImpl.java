package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddCommentPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTimelineItemEdgeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubNodeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddCommentPayloadSelectorImpl implements GitHubAddCommentPayloadSelector {

    private final Cursor cursor;

    GitHubAddCommentPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R commentEdge(
            final Function<GitHubIssueCommentEdgeSelector, R> selection) {
        return cursor.object("commentEdge", child -> selection.apply(new GitHubIssueCommentEdgeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R subject(final Function<GitHubNodeSelector, R> selection) {
        return cursor.object("subject", child -> selection.apply(new GitHubNodeSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R timelineEdge(
            final Function<GitHubIssueTimelineItemEdgeSelector, R> selection) {
        return cursor.object(
                "timelineEdge", child -> selection.apply(new GitHubIssueTimelineItemEdgeSelectorImpl(child)));
    }
}
