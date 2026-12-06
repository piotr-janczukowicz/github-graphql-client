package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubWorkflowsParametersInput(
        @Nullable Boolean doNotEnforceOnCreate, List<GitHubWorkflowFileReferenceInput> workflows) {
    public GitHubWorkflowsParametersInput {
        workflows = ListUtils.copyOf(workflows, "workflows");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("doNotEnforceOnCreate", doNotEnforceOnCreate)
                .values("workflows", workflows, GitHubWorkflowFileReferenceInput::toVariable)
                .build();
    }
}
