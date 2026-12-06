package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDraftIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectV2DraftIssuePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateProjectV2DraftIssuePayloadSelectorImpl
        implements GitHubUpdateProjectV2DraftIssuePayloadSelector {

    private final Cursor cursor;

    GitHubUpdateProjectV2DraftIssuePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R draftIssue(final Function<GitHubDraftIssueSelector, R> selection) {
        return cursor.object("draftIssue", child -> selection.apply(new GitHubDraftIssueSelectorImpl(child)));
    }
}
