package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAddVerifiableDomainInput(@Nullable String clientMutationId, String domain, String ownerId) {
    public GitHubAddVerifiableDomainInput {
        requireNonNull(domain, "domain");
        requireNonNull(ownerId, "ownerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("domain", domain)
                .value("ownerId", ownerId)
                .build();
    }
}
