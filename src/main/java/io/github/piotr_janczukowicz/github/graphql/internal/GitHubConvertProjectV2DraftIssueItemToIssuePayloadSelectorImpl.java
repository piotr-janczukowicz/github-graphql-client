package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubConvertProjectV2DraftIssueItemToIssuePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ItemSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubConvertProjectV2DraftIssueItemToIssuePayloadSelectorImpl
        implements GitHubConvertProjectV2DraftIssueItemToIssuePayloadSelector {

    private final Cursor cursor;

    GitHubConvertProjectV2DraftIssueItemToIssuePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R item(final Function<GitHubProjectV2ItemSelector, R> selection) {
        return cursor.object("item", child -> selection.apply(new GitHubProjectV2ItemSelectorImpl(child)));
    }
}
