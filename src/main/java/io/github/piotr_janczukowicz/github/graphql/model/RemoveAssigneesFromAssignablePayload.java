package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RemoveAssigneesFromAssignablePayload(
        String assignableId,
        List<String> assigneeIds,
        @Nullable String clientMutationId) {
    public RemoveAssigneesFromAssignablePayload {
        requireNonNull(assignableId, "assignableId");
        assigneeIds = ListUtils.copyOf(assigneeIds, "assigneeIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("assignableId", assignableId)
                .value("assigneeIds", assigneeIds)
                .value("clientMutationId", clientMutationId)
                .build();
    }
}
