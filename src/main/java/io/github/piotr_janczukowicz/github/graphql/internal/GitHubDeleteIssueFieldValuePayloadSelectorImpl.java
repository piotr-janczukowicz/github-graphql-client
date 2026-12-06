package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteIssueFieldValuePayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeleteIssueFieldValuePayloadSelectorImpl implements GitHubDeleteIssueFieldValuePayloadSelector {

    private final Cursor cursor;

    GitHubDeleteIssueFieldValuePayloadSelectorImpl(final Cursor cursor) {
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
    public @Nullable Boolean success() {
        return cursor.scalar("success", LeafType.BOOLEAN);
    }
}
