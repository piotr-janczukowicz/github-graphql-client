package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCreateSponsorshipsPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubCreateSponsorshipsPayloadSelectorImpl implements GitHubCreateSponsorshipsPayloadSelector {

    private final Cursor cursor;

    GitHubCreateSponsorshipsPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> sponsorables(final Function<GitHubSponsorableSelector, R> selection) {
        return cursor.list("sponsorables", child -> selection.apply(new GitHubSponsorableSelectorImpl(child)));
    }
}
