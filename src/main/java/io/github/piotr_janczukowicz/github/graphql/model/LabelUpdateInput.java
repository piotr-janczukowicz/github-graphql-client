package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record LabelUpdateInput(
        @Nullable IssueEventConfidenceLevel confidence,
        String labelId,
        @Nullable String rationale,
        @Nullable Boolean suggest) {
    public LabelUpdateInput {
        requireNonNull(labelId, "labelId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("confidence", confidence, IssueEventConfidenceLevel::value)
                .value("labelId", labelId)
                .value("rationale", rationale)
                .value("suggest", suggest)
                .build();
    }
}
