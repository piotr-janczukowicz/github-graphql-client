package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDiscussionPollOptionSelectorImpl implements GitHubDiscussionPollOptionSelector {

    private final Cursor cursor;

    GitHubDiscussionPollOptionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String option() {
        return cursor.requiredScalar("option", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R poll(final Function<GitHubDiscussionPollSelector, R> selection) {
        return cursor.object("poll", child -> selection.apply(new GitHubDiscussionPollSelectorImpl(child)));
    }

    @Override
    public int totalVoteCount() {
        return cursor.requiredScalar("totalVoteCount", LeafType.INT);
    }

    @Override
    public boolean viewerHasVoted() {
        return cursor.requiredScalar("viewerHasVoted", LeafType.BOOLEAN);
    }
}
