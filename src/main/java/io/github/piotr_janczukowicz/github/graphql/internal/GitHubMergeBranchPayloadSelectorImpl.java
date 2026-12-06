package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubMergeBranchPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubMergeBranchPayloadSelectorImpl implements GitHubMergeBranchPayloadSelector {

    private final Cursor cursor;

    GitHubMergeBranchPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R mergeCommit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("mergeCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }
}
