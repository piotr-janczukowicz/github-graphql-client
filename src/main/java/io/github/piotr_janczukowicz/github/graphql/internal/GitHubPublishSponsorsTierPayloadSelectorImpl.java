package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPublishSponsorsTierPayloadSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPublishSponsorsTierPayloadSelectorImpl implements GitHubPublishSponsorsTierPayloadSelector {

    private final Cursor cursor;

    GitHubPublishSponsorsTierPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorsTier(
            final Function<GitHubSponsorsTierSelector, R> selection) {
        return cursor.object("sponsorsTier", child -> selection.apply(new GitHubSponsorsTierSelectorImpl(child)));
    }
}
