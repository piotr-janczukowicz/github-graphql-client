package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface CopilotEndpointsSelector {

    String api();

    @Nullable String exp();

    String originTracker();

    String proxy();

    String telemetry();
}
