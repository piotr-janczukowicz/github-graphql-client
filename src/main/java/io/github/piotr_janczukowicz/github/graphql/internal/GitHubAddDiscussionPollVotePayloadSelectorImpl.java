package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddDiscussionPollVotePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddDiscussionPollVotePayloadSelectorImpl implements GitHubAddDiscussionPollVotePayloadSelector {

    private final Cursor cursor;

    GitHubAddDiscussionPollVotePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R pollOption(
            final Function<GitHubDiscussionPollOptionSelector, R> selection) {
        return cursor.object("pollOption", child -> selection.apply(new GitHubDiscussionPollOptionSelectorImpl(child)));
    }
}
