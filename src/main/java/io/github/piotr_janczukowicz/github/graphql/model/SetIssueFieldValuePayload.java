package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SetIssueFieldValuePayload(
        @Nullable String clientMutationId, List<IssueFieldCreateOrUpdateInput> issueFields, String issueId) {
    public SetIssueFieldValuePayload {
        issueFields = ListUtils.copyOf(issueFields, "issueFields");
        requireNonNull(issueId, "issueId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .values("issueFields", issueFields, IssueFieldCreateOrUpdateInput::toVariable)
                .value("issueId", issueId)
                .build();
    }
}
