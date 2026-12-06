package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateEnterpriseAdministratorRoleInput(
        @Nullable String clientMutationId, String enterpriseId, String login, GitHubEnterpriseAdministratorRole role) {
    public GitHubUpdateEnterpriseAdministratorRoleInput {
        requireNonNull(enterpriseId, "enterpriseId");
        requireNonNull(login, "login");
        requireNonNull(role, "role");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enterpriseId", enterpriseId)
                .value("login", login)
                .value("role", role, GitHubEnterpriseAdministratorRole::value)
                .build();
    }
}
