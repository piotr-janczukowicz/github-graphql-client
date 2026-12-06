package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateIssueTypePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateIssueTypePayloadSelectorImpl implements GitHubCreateIssueTypePayloadSelector {

    private final Cursor cursor;

    GitHubCreateIssueTypePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueType(final Function<GitHubIssueTypeSelector, R> selection) {
        return cursor.object("issueType", child -> selection.apply(new GitHubIssueTypeSelectorImpl(child)));
    }
}
