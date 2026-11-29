package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdateIssueFieldPayload(
        @Nullable String clientMutationId,
        @Nullable String description,
        String id,
        @Nullable String name,
        @Nullable List<IssueFieldSingleSelectOptionInput> options,
        @Nullable IssueFieldVisibility visibility) {
    public UpdateIssueFieldPayload {
        requireNonNull(id, "id");
        options = ListUtils.copy(options);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("description", description)
                .value("id", id)
                .value("name", name)
                .values("options", options, IssueFieldSingleSelectOptionInput::toVariable)
                .value("visibility", visibility, IssueFieldVisibility::value)
                .build();
    }
}
