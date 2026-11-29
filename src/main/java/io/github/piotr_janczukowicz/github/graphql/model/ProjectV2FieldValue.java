package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ProjectV2FieldValue(
        @Nullable LocalDate date,
        @Nullable String iterationId,
        @Nullable List<String> multiSelectOptionIds,
        @Nullable Double number,
        @Nullable String singleSelectOptionId,
        @Nullable String text) {
    public ProjectV2FieldValue {
        multiSelectOptionIds = ListUtils.copy(multiSelectOptionIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("date", date, Object::toString)
                .value("iterationId", iterationId)
                .value("multiSelectOptionIds", multiSelectOptionIds)
                .value("number", number)
                .value("singleSelectOptionId", singleSelectOptionId)
                .value("text", text)
                .build();
    }
}
