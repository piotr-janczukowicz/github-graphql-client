package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface DeleteProjectV2ItemPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable String deletedItemId();
}
