package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record LockLockablePayload(
        @Nullable String clientMutationId, @Nullable LockReason lockReason, String lockableId) {
    public LockLockablePayload {
        requireNonNull(lockableId, "lockableId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("lockReason", lockReason, LockReason::value)
                .value("lockableId", lockableId)
                .build();
    }
}
