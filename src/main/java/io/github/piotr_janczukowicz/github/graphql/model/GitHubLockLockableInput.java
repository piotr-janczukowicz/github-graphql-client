package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubLockLockableInput(
        @Nullable String clientMutationId, @Nullable GitHubLockReason lockReason, String lockableId) {
    public GitHubLockLockableInput {
        requireNonNull(lockableId, "lockableId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("lockReason", lockReason, GitHubLockReason::value)
                .value("lockableId", lockableId)
                .build();
    }
}
