package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateDeploymentStatusPayload(
        @Nullable Boolean autoInactive,
        @Nullable String clientMutationId,
        String deploymentId,
        @Nullable String description,
        @Nullable String environment,
        @Nullable String environmentUrl,
        @Nullable String logUrl,
        DeploymentStatusState state) {
    public CreateDeploymentStatusPayload {
        requireNonNull(deploymentId, "deploymentId");
        requireNonNull(state, "state");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("autoInactive", autoInactive)
                .value("clientMutationId", clientMutationId)
                .value("deploymentId", deploymentId)
                .value("description", description)
                .value("environment", environment)
                .value("environmentUrl", environmentUrl)
                .value("logUrl", logUrl)
                .value("state", state, DeploymentStatusState::value)
                .build();
    }
}
