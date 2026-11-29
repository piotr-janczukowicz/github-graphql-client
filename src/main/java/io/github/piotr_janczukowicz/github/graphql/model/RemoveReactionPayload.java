package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RemoveReactionPayload(@Nullable String clientMutationId, ReactionContent content, String subjectId) {
    public RemoveReactionPayload {
        requireNonNull(content, "content");
        requireNonNull(subjectId, "subjectId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("content", content, ReactionContent::value)
                .value("subjectId", subjectId)
                .build();
    }
}
