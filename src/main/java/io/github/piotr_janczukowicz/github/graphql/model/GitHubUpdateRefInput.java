package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateRefInput(
        @Nullable String clientMutationId, @Nullable Boolean force, String oid, String refId) {
    public GitHubUpdateRefInput {
        requireNonNull(oid, "oid");
        requireNonNull(refId, "refId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("force", force)
                .value("oid", oid)
                .value("refId", refId)
                .build();
    }
}
