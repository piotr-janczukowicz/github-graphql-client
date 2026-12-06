package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdateSponsorshipPreferencesPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdateSponsorshipPreferencesPayloadSelectorImpl
        implements GitHubUpdateSponsorshipPreferencesPayloadSelector {

    private final Cursor cursor;

    GitHubUpdateSponsorshipPreferencesPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorship(
            final Function<GitHubSponsorshipSelector, R> selection) {
        return cursor.object("sponsorship", child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)));
    }
}
