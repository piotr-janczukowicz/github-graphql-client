package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record WorkflowFileReferenceInput(
        String path,
        @Nullable String ref,
        Integer repositoryId,
        @Nullable String sha) {
    public WorkflowFileReferenceInput {
        requireNonNull(path, "path");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("path", path)
                .value("ref", ref)
                .value("repositoryId", repositoryId)
                .value("sha", sha)
                .build();
    }
}
