package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateIssueFieldInput(
        @Nullable String clientMutationId,
        GitHubIssueFieldDataType dataType,
        @Nullable String description,
        String name,
        @Nullable List<GitHubIssueFieldSingleSelectOptionInput> options,
        String ownerId,
        @Nullable GitHubIssueFieldVisibility visibility) {
    public GitHubCreateIssueFieldInput {
        requireNonNull(dataType, "dataType");
        requireNonNull(name, "name");
        options = ListUtils.copy(options);
        requireNonNull(ownerId, "ownerId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("dataType", dataType, GitHubIssueFieldDataType::value)
                .value("description", description)
                .value("name", name)
                .values("options", options, GitHubIssueFieldSingleSelectOptionInput::toVariable)
                .value("ownerId", ownerId)
                .value("visibility", visibility, GitHubIssueFieldVisibility::value)
                .build();
    }
}
