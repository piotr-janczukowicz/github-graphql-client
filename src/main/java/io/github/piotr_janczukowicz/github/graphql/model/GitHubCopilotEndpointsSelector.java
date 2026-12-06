package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubCopilotEndpointsSelector {

    String api();

    @Nullable String exp();

    String originTracker();

    String proxy();

    String telemetry();
}
