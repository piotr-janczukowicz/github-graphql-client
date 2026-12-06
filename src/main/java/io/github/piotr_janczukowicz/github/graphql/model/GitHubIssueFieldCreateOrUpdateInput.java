package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubIssueFieldCreateOrUpdateInput(
        @Nullable GitHubIssueEventConfidenceLevel confidence,
        @Nullable String dateValue,
        @Nullable Boolean delete,
        String fieldId,
        @Nullable List<String> multiSelectOptionIds,
        @Nullable Double numberValue,
        @Nullable String rationale,
        @Nullable String singleSelectOptionId,
        @Nullable Boolean suggest,
        @Nullable String textValue) {
    public GitHubIssueFieldCreateOrUpdateInput {
        requireNonNull(fieldId, "fieldId");
        multiSelectOptionIds = ListUtils.copy(multiSelectOptionIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("confidence", confidence, GitHubIssueEventConfidenceLevel::value)
                .value("dateValue", dateValue)
                .value("delete", delete)
                .value("fieldId", fieldId)
                .value("multiSelectOptionIds", multiSelectOptionIds)
                .value("numberValue", numberValue)
                .value("rationale", rationale)
                .value("singleSelectOptionId", singleSelectOptionId)
                .value("suggest", suggest)
                .value("textValue", textValue)
                .build();
    }
}
