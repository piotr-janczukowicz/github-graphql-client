package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDeleteRepositoryCustomPropertyPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryCustomPropertySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDeleteRepositoryCustomPropertyPayloadSelectorImpl
        implements GitHubDeleteRepositoryCustomPropertyPayloadSelector {

    private final Cursor cursor;

    GitHubDeleteRepositoryCustomPropertyPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repositoryCustomProperty(
            final Function<GitHubRepositoryCustomPropertySelector, R> selection) {
        return cursor.object(
                "repositoryCustomProperty",
                child -> selection.apply(new GitHubRepositoryCustomPropertySelectorImpl(child)));
    }
}
