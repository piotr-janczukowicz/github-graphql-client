package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsListingSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUpdatePatreonSponsorabilityPayloadSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubUpdatePatreonSponsorabilityPayloadSelectorImpl
        implements GitHubUpdatePatreonSponsorabilityPayloadSelector {

    private final Cursor cursor;

    GitHubUpdatePatreonSponsorabilityPayloadSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientMutationId() {
        return cursor.scalar("clientMutationId", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorsListing(
            final Function<GitHubSponsorsListingSelector, R> selection) {
        return cursor.object("sponsorsListing", child -> selection.apply(new GitHubSponsorsListingSelectorImpl(child)));
    }
}
