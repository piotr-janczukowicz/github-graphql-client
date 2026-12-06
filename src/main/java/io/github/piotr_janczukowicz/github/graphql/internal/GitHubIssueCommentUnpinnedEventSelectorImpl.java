package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentUnpinnedEventSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueCommentUnpinnedEventSelectorImpl implements GitHubIssueCommentUnpinnedEventSelector {

    private final Cursor cursor;

    GitHubIssueCommentUnpinnedEventSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R actor(final Function<GitHubActorSelector, R> selection) {
        return cursor.object("actor", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueComment(
            final Function<GitHubIssueCommentSelector, R> selection) {
        return cursor.object("issueComment", child -> selection.apply(new GitHubIssueCommentSelectorImpl(child)));
    }
}
