package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateIpAllowListEntryInput(
        String allowListValue,
        @Nullable String clientMutationId,
        String ipAllowListEntryId,
        Boolean isActive,
        @Nullable String name) {
    public GitHubUpdateIpAllowListEntryInput {
        requireNonNull(allowListValue, "allowListValue");
        requireNonNull(ipAllowListEntryId, "ipAllowListEntryId");
        requireNonNull(isActive, "isActive");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("allowListValue", allowListValue)
                .value("clientMutationId", clientMutationId)
                .value("ipAllowListEntryId", ipAllowListEntryId)
                .value("isActive", isActive)
                .value("name", name)
                .build();
    }
}
