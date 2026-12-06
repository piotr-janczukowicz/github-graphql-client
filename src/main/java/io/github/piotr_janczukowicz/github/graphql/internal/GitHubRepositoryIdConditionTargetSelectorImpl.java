package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryIdConditionTargetSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;

final class GitHubRepositoryIdConditionTargetSelectorImpl implements GitHubRepositoryIdConditionTargetSelector {

    private final Cursor cursor;

    GitHubRepositoryIdConditionTargetSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public List<String> repositoryIds() {
        return cursor.requiredScalarList("repositoryIds", LeafType.STRING);
    }
}
