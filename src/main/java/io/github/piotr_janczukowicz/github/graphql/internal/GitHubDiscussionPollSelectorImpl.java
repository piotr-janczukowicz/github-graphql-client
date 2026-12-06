package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollOptionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionPollSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDiscussionSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDiscussionPollSelectorImpl implements GitHubDiscussionPollSelector {

    private final Cursor cursor;

    GitHubDiscussionPollSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R discussion(final Function<GitHubDiscussionSelector, R> selection) {
        return cursor.object("discussion", child -> selection.apply(new GitHubDiscussionSelectorImpl(child)));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> options(
            final Paging paging,
            final GitHubDiscussionPollOptionsFilter filter,
            final Function<GitHubDiscussionPollOptionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "options",
                child -> selection.apply(new GitHubDiscussionPollOptionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "orderBy",
                        "DiscussionPollOptionOrder",
                        filter.orderBy(),
                        GitHubDiscussionPollOptionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> options(
            final Paging paging, final Function<GitHubDiscussionPollOptionSelector, R> selection) {
        return options(
                paging, GitHubDiscussionPollOptionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String question() {
        return cursor.requiredScalar("question", LeafType.STRING);
    }

    @Override
    public int totalVoteCount() {
        return cursor.requiredScalar("totalVoteCount", LeafType.INT);
    }

    @Override
    public boolean viewerCanVote() {
        return cursor.requiredScalar("viewerCanVote", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerHasVoted() {
        return cursor.requiredScalar("viewerHasVoted", LeafType.BOOLEAN);
    }
}
