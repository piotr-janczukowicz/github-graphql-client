package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record MergeBranchPayload(
        @Nullable String authorEmail,
        String base,
        @Nullable String clientMutationId,
        @Nullable String commitMessage,
        String head,
        String repositoryId) {
    public MergeBranchPayload {
        requireNonNull(base, "base");
        requireNonNull(head, "head");
        requireNonNull(repositoryId, "repositoryId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("authorEmail", authorEmail)
                .value("base", base)
                .value("clientMutationId", clientMutationId)
                .value("commitMessage", commitMessage)
                .value("head", head)
                .value("repositoryId", repositoryId)
                .build();
    }
}
