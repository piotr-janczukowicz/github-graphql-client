package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record IssueFieldValueFilter(
        @Nullable String dateValue,
        @Nullable String fieldId,
        @Nullable String fieldName,
        @Nullable List<String> multiSelectOptionIds,
        @Nullable List<String> multiSelectOptionValues,
        @Nullable Double numberValue,
        @Nullable String singleSelectOptionId,
        @Nullable String singleSelectOptionValue,
        @Nullable String textValue) {
    public IssueFieldValueFilter {
        multiSelectOptionIds = ListUtils.copy(multiSelectOptionIds);
        multiSelectOptionValues = ListUtils.copy(multiSelectOptionValues);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("dateValue", dateValue)
                .value("fieldId", fieldId)
                .value("fieldName", fieldName)
                .value("multiSelectOptionIds", multiSelectOptionIds)
                .value("multiSelectOptionValues", multiSelectOptionValues)
                .value("numberValue", numberValue)
                .value("singleSelectOptionId", singleSelectOptionId)
                .value("singleSelectOptionValue", singleSelectOptionValue)
                .value("textValue", textValue)
                .build();
    }
}
