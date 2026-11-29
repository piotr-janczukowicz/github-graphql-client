package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface DeletePackageVersionPayloadSelector {

    @Nullable String clientMutationId();

    @Nullable Boolean success();
}
