package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteIssueFieldPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeleteIssueFieldPayloadSelectorImpl implements GitHubDeleteIssueFieldPayloadSelector {

    private final Cursor cursor;

    GitHubDeleteIssueFieldPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R issueField(final Function<GitHubIssueFieldsSelector, R> selection) {
        return cursor.object("issueField", child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)));
    }
}
