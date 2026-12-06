package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCheckSuiteAutoTriggerPreference(String appId, Boolean setting) {
    public GitHubCheckSuiteAutoTriggerPreference {
        requireNonNull(appId, "appId");
        requireNonNull(setting, "setting");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("appId", appId)
                .value("setting", setting)
                .build();
    }
}
