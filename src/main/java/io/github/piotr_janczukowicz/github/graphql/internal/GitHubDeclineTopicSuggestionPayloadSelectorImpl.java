package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeclineTopicSuggestionPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeclineTopicSuggestionPayloadSelectorImpl implements GitHubDeclineTopicSuggestionPayloadSelector {

    private final Cursor cursor;

    GitHubDeclineTopicSuggestionPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R topic(final Function<GitHubTopicSelector, R> selection) {
        return cursor.object("topic", child -> selection.apply(new GitHubTopicSelectorImpl(child)));
    }
}
