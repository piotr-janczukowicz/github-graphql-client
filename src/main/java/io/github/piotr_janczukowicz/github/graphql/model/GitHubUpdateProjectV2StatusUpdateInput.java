package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateProjectV2StatusUpdateInput(
        @Nullable String body,
        @Nullable String clientMutationId,
        @Nullable LocalDate startDate,
        @Nullable GitHubProjectV2StatusUpdateStatus status,
        String statusUpdateId,
        @Nullable LocalDate targetDate) {
    public GitHubUpdateProjectV2StatusUpdateInput {
        requireNonNull(statusUpdateId, "statusUpdateId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("startDate", startDate, Object::toString)
                .value("status", status, GitHubProjectV2StatusUpdateStatus::value)
                .value("statusUpdateId", statusUpdateId)
                .value("targetDate", targetDate, Object::toString)
                .build();
    }
}
