package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ProjectV2IterationFieldConfigurationInput(
        Integer duration, List<ProjectV2Iteration> iterations, LocalDate startDate) {
    public ProjectV2IterationFieldConfigurationInput {
        requireNonNull(duration, "duration");
        iterations = ListUtils.copyOf(iterations, "iterations");
        requireNonNull(startDate, "startDate");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("duration", duration)
                .values("iterations", iterations, ProjectV2Iteration::toVariable)
                .value("startDate", startDate, Object::toString)
                .build();
    }
}
