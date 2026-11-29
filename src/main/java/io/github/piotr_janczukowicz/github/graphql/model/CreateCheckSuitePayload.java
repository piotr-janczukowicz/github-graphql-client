package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateCheckSuitePayload(@Nullable String clientMutationId, String headSha, String repositoryId) {
    public CreateCheckSuitePayload {
        requireNonNull(headSha, "headSha");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("headSha", headSha)
                .value("repositoryId", repositoryId)
                .build();
    }
}
