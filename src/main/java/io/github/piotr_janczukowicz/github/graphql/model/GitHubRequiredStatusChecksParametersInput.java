package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRequiredStatusChecksParametersInput(
        @Nullable Boolean doNotEnforceOnCreate,
        List<GitHubStatusCheckConfigurationInput> requiredStatusChecks,
        Boolean strictRequiredStatusChecksPolicy) {
    public GitHubRequiredStatusChecksParametersInput {
        requiredStatusChecks = ListUtils.copyOf(requiredStatusChecks, "requiredStatusChecks");
        requireNonNull(strictRequiredStatusChecksPolicy, "strictRequiredStatusChecksPolicy");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("doNotEnforceOnCreate", doNotEnforceOnCreate)
                .values("requiredStatusChecks", requiredStatusChecks, GitHubStatusCheckConfigurationInput::toVariable)
                .value("strictRequiredStatusChecksPolicy", strictRequiredStatusChecksPolicy)
                .build();
    }
}
