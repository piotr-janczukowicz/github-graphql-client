package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AddLabelsToLabelablePayload(
        @Nullable String clientMutationId,
        @Nullable List<String> labelIds,
        String labelableId,
        @Nullable List<LabelUpdateInput> labels) {
    public AddLabelsToLabelablePayload {
        labelIds = ListUtils.copy(labelIds);
        requireNonNull(labelableId, "labelableId");
        labels = ListUtils.copy(labels);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("labelIds", labelIds)
                .value("labelableId", labelableId)
                .values("labels", labels, LabelUpdateInput::toVariable)
                .build();
    }
}
