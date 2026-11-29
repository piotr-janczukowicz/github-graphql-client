package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RemoveLabelsFromLabelablePayload(
        @Nullable String clientMutationId, List<String> labelIds, String labelableId) {
    public RemoveLabelsFromLabelablePayload {
        labelIds = ListUtils.copyOf(labelIds, "labelIds");
        requireNonNull(labelableId, "labelableId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("labelIds", labelIds)
                .value("labelableId", labelableId)
                .build();
    }
}
