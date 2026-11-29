package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record MinimizeCommentPayload(
        ReportedContentClassifiers classifier, @Nullable String clientMutationId, String subjectId) {
    public MinimizeCommentPayload {
        requireNonNull(classifier, "classifier");
        requireNonNull(subjectId, "subjectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("classifier", classifier, ReportedContentClassifiers::value)
                .value("clientMutationId", clientMutationId)
                .value("subjectId", subjectId)
                .build();
    }
}
