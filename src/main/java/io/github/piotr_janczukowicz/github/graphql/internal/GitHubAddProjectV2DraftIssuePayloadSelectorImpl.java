package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAddProjectV2DraftIssuePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAddProjectV2DraftIssuePayloadSelectorImpl implements GitHubAddProjectV2DraftIssuePayloadSelector {

    private final Cursor cursor;

    GitHubAddProjectV2DraftIssuePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectItem(
            final Function<GitHubProjectV2ItemSelector, R> selection) {
        return cursor.object("projectItem", child -> selection.apply(new GitHubProjectV2ItemSelectorImpl(child)));
    }
}
