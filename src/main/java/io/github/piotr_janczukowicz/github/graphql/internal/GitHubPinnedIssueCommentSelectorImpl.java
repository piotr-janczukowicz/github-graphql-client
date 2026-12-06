package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPinnedIssueCommentSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.math.BigInteger;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPinnedIssueCommentSelectorImpl implements GitHubPinnedIssueCommentSelector {

    private final Cursor cursor;

    GitHubPinnedIssueCommentSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable BigInteger fullDatabaseId() {
        return cursor.scalar("fullDatabaseId", LeafType.BIG_INTEGER);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R issue(final Function<GitHubIssueSelector, R> selection) {
        return cursor.requiredObject("issue", child -> selection.apply(new GitHubIssueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R issueComment(final Function<GitHubIssueCommentSelector, R> selection) {
        return cursor.requiredObject(
                "issueComment", child -> selection.apply(new GitHubIssueCommentSelectorImpl(child)));
    }

    @Override
    public Instant pinnedAt() {
        return cursor.requiredScalar("pinnedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> R pinnedBy(final Function<GitHubActorSelector, R> selection) {
        return cursor.requiredObject("pinnedBy", child -> selection.apply(new GitHubActorSelectorImpl(child)));
    }
}
