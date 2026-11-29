package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateIssueFieldPayload(
        @Nullable String clientMutationId,
        IssueFieldDataType dataType,
        @Nullable String description,
        String name,
        @Nullable List<IssueFieldSingleSelectOptionInput> options,
        String ownerId,
        @Nullable IssueFieldVisibility visibility) {
    public CreateIssueFieldPayload {
        requireNonNull(dataType, "dataType");
        requireNonNull(name, "name");
        options = ListUtils.copy(options);
        requireNonNull(ownerId, "ownerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("dataType", dataType, IssueFieldDataType::value)
                .value("description", description)
                .value("name", name)
                .values("options", options, IssueFieldSingleSelectOptionInput::toVariable)
                .value("ownerId", ownerId)
                .value("visibility", visibility, IssueFieldVisibility::value)
                .build();
    }
}
