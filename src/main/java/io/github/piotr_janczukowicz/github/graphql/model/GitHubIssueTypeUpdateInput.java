package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubIssueTypeUpdateInput(
        @Nullable GitHubIssueEventConfidenceLevel confidence,
        @Nullable OptionalNull<String> issueTypeId,
        @Nullable String rationale,
        @Nullable Boolean suggest) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("confidence", confidence, GitHubIssueEventConfidenceLevel::value)
                .clearable("issueTypeId", issueTypeId)
                .value("rationale", rationale)
                .value("suggest", suggest)
                .build();
    }
}
