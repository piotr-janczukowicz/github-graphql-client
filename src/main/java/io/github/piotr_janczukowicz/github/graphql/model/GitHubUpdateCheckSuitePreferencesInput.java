package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateCheckSuitePreferencesInput(
        List<GitHubCheckSuiteAutoTriggerPreference> autoTriggerPreferences,
        @Nullable String clientMutationId,
        String repositoryId) {
    public GitHubUpdateCheckSuitePreferencesInput {
        autoTriggerPreferences = ListUtils.copyOf(autoTriggerPreferences, "autoTriggerPreferences");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values(
                        "autoTriggerPreferences",
                        autoTriggerPreferences,
                        GitHubCheckSuiteAutoTriggerPreference::toVariable)
                .value("clientMutationId", clientMutationId)
                .value("repositoryId", repositoryId)
                .build();
    }
}
