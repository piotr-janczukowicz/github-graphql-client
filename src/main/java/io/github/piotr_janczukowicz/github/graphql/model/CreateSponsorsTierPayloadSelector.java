package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface CreateSponsorsTierPayloadSelector {

    @Nullable String clientMutationId();

    <R> @Nullable R sponsorsTier(Function<SponsorsTierSelector, R> selection);
}
