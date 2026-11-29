package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateProjectV2StatusUpdatePayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        String projectId,
        @Nullable LocalDate startDate,
        @Nullable ProjectV2StatusUpdateStatus status,
        @Nullable LocalDate targetDate) {
    public CreateProjectV2StatusUpdatePayload {
        requireNonNull(projectId, "projectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("projectId", projectId)
                .value("startDate", startDate, Object::toString)
                .value("status", status, ProjectV2StatusUpdateStatus::value)
                .value("targetDate", targetDate, Object::toString)
                .build();
    }
}
