package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubProjectV2ActorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateProjectV2CollaboratorsPayloadSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateProjectV2CollaboratorsPayloadSelectorImpl
        implements GitHubUpdateProjectV2CollaboratorsPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateProjectV2CollaboratorsPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> collaborators(
            final Paging paging, final Function<GitHubProjectV2ActorSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "collaborators",
                child -> selection.apply(new GitHubProjectV2ActorSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }
}
