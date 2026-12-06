package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRequiredDeploymentsParametersInput(List<String> requiredDeploymentEnvironments) {
    public GitHubRequiredDeploymentsParametersInput {
        requiredDeploymentEnvironments =
                ListUtils.copyOf(requiredDeploymentEnvironments, "requiredDeploymentEnvironments");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("requiredDeploymentEnvironments", requiredDeploymentEnvironments)
                .build();
    }
}
