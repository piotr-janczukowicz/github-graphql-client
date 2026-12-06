package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubConvertProjectCardNoteToIssuePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectCardSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

@Deprecated
final class GitHubConvertProjectCardNoteToIssuePayloadSelectorImpl
        implements GitHubConvertProjectCardNoteToIssuePayloadSelector {

    private final Cursor cursor;

    GitHubConvertProjectCardNoteToIssuePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R projectCard(
            final Function<GitHubProjectCardSelector, R> selection) {
        return cursor.object("projectCard", child -> selection.apply(new GitHubProjectCardSelectorImpl(child)));
    }
}
