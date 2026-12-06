package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateIpAllowListEntryInput(
        String allowListValue,
        @Nullable String clientMutationId,
        Boolean isActive,
        @Nullable String name,
        String ownerId) {
    public GitHubCreateIpAllowListEntryInput {
        requireNonNull(allowListValue, "allowListValue");
        requireNonNull(isActive, "isActive");
        requireNonNull(ownerId, "ownerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("allowListValue", allowListValue)
                .value("clientMutationId", clientMutationId)
                .value("isActive", isActive)
                .value("name", name)
                .value("ownerId", ownerId)
                .build();
    }
}
