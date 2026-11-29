package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
@Deprecated
public record MoveProjectColumnPayload(
        @Nullable OptionalNull<String> afterColumnId,
        @Nullable String clientMutationId,
        String columnId) {
    public MoveProjectColumnPayload {
        requireNonNull(columnId, "columnId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .clearable("afterColumnId", afterColumnId)
                .value("clientMutationId", clientMutationId)
                .value("columnId", columnId)
                .build();
    }
}
