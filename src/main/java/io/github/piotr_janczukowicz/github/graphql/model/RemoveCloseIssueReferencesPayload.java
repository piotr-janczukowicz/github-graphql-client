package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RemoveCloseIssueReferencesPayload(
        @Nullable String clientMutationId, String issueId, List<String> pullRequestIds) {
    public RemoveCloseIssueReferencesPayload {
        requireNonNull(issueId, "issueId");
        pullRequestIds = ListUtils.copyOf(pullRequestIds, "pullRequestIds");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("issueId", issueId)
                .value("pullRequestIds", pullRequestIds)
                .build();
    }
}
