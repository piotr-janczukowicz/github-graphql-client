package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RequiredDeploymentsParametersInput(List<String> requiredDeploymentEnvironments) {
    public RequiredDeploymentsParametersInput {
        requiredDeploymentEnvironments =
                ListUtils.copyOf(requiredDeploymentEnvironments, "requiredDeploymentEnvironments");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("requiredDeploymentEnvironments", requiredDeploymentEnvironments)
                .build();
    }
}
