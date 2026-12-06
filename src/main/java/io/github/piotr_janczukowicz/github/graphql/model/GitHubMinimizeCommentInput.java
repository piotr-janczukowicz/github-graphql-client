package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubMinimizeCommentInput(
        GitHubReportedContentClassifiers classifier,
        @Nullable String clientMutationId,
        String subjectId) {
    public GitHubMinimizeCommentInput {
        requireNonNull(classifier, "classifier");
        requireNonNull(subjectId, "subjectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("classifier", classifier, GitHubReportedContentClassifiers::value)
                .value("clientMutationId", clientMutationId)
                .value("subjectId", subjectId)
                .build();
    }
}
