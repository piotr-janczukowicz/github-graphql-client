package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2FieldConfigurationSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2SortByFieldSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubProjectV2SortByFieldSelectorImpl implements GitHubProjectV2SortByFieldSelector {

    private final Cursor cursor;

    GitHubProjectV2SortByFieldSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubOrderDirection direction() {
        return cursor.requiredScalar("direction", LeafType.ofEnum(GitHubOrderDirection::of, GitHubOrderDirection.ASC));
    }

    @Override
    public <R extends @Nullable Object> R field(
            final Function<GitHubProjectV2FieldConfigurationSelector, R> selection) {
        return cursor.requiredObject(
                "field", child -> selection.apply(new GitHubProjectV2FieldConfigurationSelectorImpl(child)));
    }
}
