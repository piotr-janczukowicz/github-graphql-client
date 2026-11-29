package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateUserListsForItemPayload(
        @Nullable String clientMutationId,
        String itemId,
        List<String> listIds,
        @Nullable List<String> suggestedListIds) {
    public UpdateUserListsForItemPayload {
        requireNonNull(itemId, "itemId");
        listIds = ListUtils.copyOf(listIds, "listIds");
        suggestedListIds = ListUtils.copy(suggestedListIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("itemId", itemId)
                .value("listIds", listIds)
                .value("suggestedListIds", suggestedListIds)
                .build();
    }
}
