package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record IssueTypeUpdateInput(
        @Nullable IssueEventConfidenceLevel confidence,
        @Nullable OptionalNull<String> issueTypeId,
        @Nullable String rationale,
        @Nullable Boolean suggest) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("confidence", confidence, IssueEventConfidenceLevel::value)
                .clearable("issueTypeId", issueTypeId)
                .value("rationale", rationale)
                .value("suggest", suggest)
                .build();
    }
}
