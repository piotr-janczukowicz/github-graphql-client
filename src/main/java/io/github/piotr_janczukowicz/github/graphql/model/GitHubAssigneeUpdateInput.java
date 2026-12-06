package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubAssigneeUpdateInput(
        String actorId,
        @Nullable GitHubIssueEventConfidenceLevel confidence,
        @Nullable String rationale,
        @Nullable Boolean suggest) {
    public GitHubAssigneeUpdateInput {
        requireNonNull(actorId, "actorId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("actorId", actorId)
                .value("confidence", confidence, GitHubIssueEventConfidenceLevel::value)
                .value("rationale", rationale)
                .value("suggest", suggest)
                .build();
    }
}
