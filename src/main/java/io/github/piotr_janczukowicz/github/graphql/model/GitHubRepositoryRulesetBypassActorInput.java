package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.math.BigInteger;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRepositoryRulesetBypassActorInput(
        @Nullable String actorId,
        GitHubRepositoryRulesetBypassActorBypassMode bypassMode,
        @Nullable Boolean deployKey,
        @Nullable Boolean enterpriseOwner,
        @Deprecated @Nullable Boolean enterpriseRole,
        @Nullable BigInteger enterpriseRoleDatabaseId,
        @Nullable Boolean organizationAdmin,
        @Nullable Integer repositoryRoleDatabaseId) {
    public GitHubRepositoryRulesetBypassActorInput {
        requireNonNull(bypassMode, "bypassMode");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("actorId", actorId)
                .value("bypassMode", bypassMode, GitHubRepositoryRulesetBypassActorBypassMode::value)
                .value("deployKey", deployKey)
                .value("enterpriseOwner", enterpriseOwner)
                .value("enterpriseRole", enterpriseRole)
                .value("enterpriseRoleDatabaseId", enterpriseRoleDatabaseId, Object::toString)
                .value("organizationAdmin", organizationAdmin)
                .value("repositoryRoleDatabaseId", repositoryRoleDatabaseId)
                .build();
    }
}
