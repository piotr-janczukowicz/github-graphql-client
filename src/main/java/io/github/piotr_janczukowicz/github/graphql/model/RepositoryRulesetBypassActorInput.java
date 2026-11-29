package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.math.BigInteger;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RepositoryRulesetBypassActorInput(
        @Nullable String actorId,
        RepositoryRulesetBypassActorBypassMode bypassMode,
        @Nullable Boolean deployKey,
        @Nullable Boolean enterpriseOwner,
        @Deprecated @Nullable Boolean enterpriseRole,
        @Nullable BigInteger enterpriseRoleDatabaseId,
        @Nullable Boolean organizationAdmin,
        @Nullable Integer repositoryRoleDatabaseId) {
    public RepositoryRulesetBypassActorInput {
        requireNonNull(bypassMode, "bypassMode");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("actorId", actorId)
                .value("bypassMode", bypassMode, RepositoryRulesetBypassActorBypassMode::value)
                .value("deployKey", deployKey)
                .value("enterpriseOwner", enterpriseOwner)
                .value("enterpriseRole", enterpriseRole)
                .value("enterpriseRoleDatabaseId", enterpriseRoleDatabaseId, Object::toString)
                .value("organizationAdmin", organizationAdmin)
                .value("repositoryRoleDatabaseId", repositoryRoleDatabaseId)
                .build();
    }
}
