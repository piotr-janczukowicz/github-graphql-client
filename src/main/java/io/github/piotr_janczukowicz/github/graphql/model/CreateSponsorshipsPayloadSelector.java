package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface CreateSponsorshipsPayloadSelector {

    @Nullable String clientMutationId();

    <R> List<R> sponsorables(Function<SponsorableSelector, R> selection);
}
