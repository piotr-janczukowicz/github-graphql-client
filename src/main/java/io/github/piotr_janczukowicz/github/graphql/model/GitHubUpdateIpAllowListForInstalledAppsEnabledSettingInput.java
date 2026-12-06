package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput(
        @Nullable String clientMutationId,
        String ownerId,
        GitHubIpAllowListForInstalledAppsEnabledSettingValue settingValue) {
    public GitHubUpdateIpAllowListForInstalledAppsEnabledSettingInput {
        requireNonNull(ownerId, "ownerId");
        requireNonNull(settingValue, "settingValue");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("ownerId", ownerId)
                .value("settingValue", settingValue, GitHubIpAllowListForInstalledAppsEnabledSettingValue::value)
                .build();
    }
}
