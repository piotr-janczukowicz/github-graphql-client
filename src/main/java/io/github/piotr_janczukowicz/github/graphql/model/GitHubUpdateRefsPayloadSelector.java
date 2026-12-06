package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubUpdateRefsPayloadSelector {

    @Nullable String clientMutationId();
}
