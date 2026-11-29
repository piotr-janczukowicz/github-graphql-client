package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateCheckRunPayload(
        @Nullable List<CheckRunAction> actions,
        @Nullable String clientMutationId,
        @Nullable Instant completedAt,
        @Nullable CheckConclusionState conclusion,
        @Nullable String detailsUrl,
        @Nullable String externalId,
        String headSha,
        String name,
        @Nullable CheckRunOutput output,
        String repositoryId,
        @Nullable Instant startedAt,
        @Nullable RequestableCheckStatusState status) {
    public CreateCheckRunPayload {
        actions = ListUtils.copy(actions);
        requireNonNull(headSha, "headSha");
        requireNonNull(name, "name");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .values("actions", actions, CheckRunAction::toVariable)
                .value("clientMutationId", clientMutationId)
                .value("completedAt", completedAt, Object::toString)
                .value("conclusion", conclusion, CheckConclusionState::value)
                .value("detailsUrl", detailsUrl)
                .value("externalId", externalId)
                .value("headSha", headSha)
                .value("name", name)
                .value("output", output, CheckRunOutput::toVariable)
                .value("repositoryId", repositoryId)
                .value("startedAt", startedAt, Object::toString)
                .value("status", status, RequestableCheckStatusState::value)
                .build();
    }
}
