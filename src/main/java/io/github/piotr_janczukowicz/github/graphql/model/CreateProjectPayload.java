package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record CreateProjectPayload(
        @Nullable String body,
        @Nullable String clientMutationId,
        String name,
        String ownerId,
        @Nullable List<String> repositoryIds,
        @Nullable ProjectTemplate template) {
    public CreateProjectPayload {
        requireNonNull(name, "name");
        requireNonNull(ownerId, "ownerId");
        repositoryIds = ListUtils.copy(repositoryIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("name", name)
                .value("ownerId", ownerId)
                .value("repositoryIds", repositoryIds)
                .value("template", template, ProjectTemplate::value)
                .build();
    }
}
