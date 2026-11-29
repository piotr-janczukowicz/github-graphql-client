package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface UpdatePatreonSponsorabilityPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R sponsorsListing(Function<SponsorsListingSelector, R> selection);
}
