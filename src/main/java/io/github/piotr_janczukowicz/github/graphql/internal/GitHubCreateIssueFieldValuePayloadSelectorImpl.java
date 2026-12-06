package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateIssueFieldValuePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldValueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateIssueFieldValuePayloadSelectorImpl implements GitHubCreateIssueFieldValuePayloadSelector {

    private final Cursor cursor;

    GitHubCreateIssueFieldValuePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issue(final Function<GitHubIssueSelector, R> selection) {
        return cursor.object("issue", child -> selection.apply(new GitHubIssueSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueFieldValue(
            final Function<GitHubIssueFieldValueSelector, R> selection) {
        return cursor.object("issueFieldValue", child -> selection.apply(new GitHubIssueFieldValueSelectorImpl(child)));
    }
}
