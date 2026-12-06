package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteIssueTypePayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import org.jspecify.annotations.Nullable;

final class GitHubDeleteIssueTypePayloadSelectorImpl implements GitHubDeleteIssueTypePayloadSelector {

    private final Cursor cursor;

    GitHubDeleteIssueTypePayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public @Nullable String deletedIssueTypeId() {
        return cursor.scalar("deletedIssueTypeId", LeafType.STRING);
    }
}
