package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RejectPendingIssueSuggestionsPayload(
        String actorId,
        @Nullable String clientMutationId,
        String issueId,
        List<PendingIssueSuggestionRef> suggestions) {
    public RejectPendingIssueSuggestionsPayload {
        requireNonNull(actorId, "actorId");
        requireNonNull(issueId, "issueId");
        suggestions = ListUtils.copyOf(suggestions, "suggestions");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("actorId", actorId)
                .value("clientMutationId", clientMutationId)
                .value("issueId", issueId)
                .values("suggestions", suggestions, PendingIssueSuggestionRef::toVariable)
                .build();
    }
}
