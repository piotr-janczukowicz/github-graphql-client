package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInput(
        @Nullable String clientMutationId,
        String enterpriseId,
        GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
    public GitHubUpdateEnterpriseMembersCanDeleteIssuesSettingInput {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(settingValue, "settingValue");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("settingValue", settingValue, GitHubEnterpriseEnabledDisabledSettingValue::value)
                .build();
    }
}
