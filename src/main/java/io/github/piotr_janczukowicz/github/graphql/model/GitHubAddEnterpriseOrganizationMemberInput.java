package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAddEnterpriseOrganizationMemberInput(
        @Nullable String clientMutationId,
        String enterpriseId,
        String organizationId,
        @Nullable GitHubOrganizationMemberRole role,
        List<String> userIds) {
    public GitHubAddEnterpriseOrganizationMemberInput {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(organizationId, "organizationId");
        userIds = ListUtils.copyOf(userIds, "userIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("organizationId", organizationId)
                .value("role", role, GitHubOrganizationMemberRole::value)
                .value("userIds", userIds)
                .build();
    }
}
