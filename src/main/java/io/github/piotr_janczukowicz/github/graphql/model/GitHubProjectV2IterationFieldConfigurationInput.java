package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubProjectV2IterationFieldConfigurationInput(
        Integer duration, List<GitHubProjectV2Iteration> iterations, LocalDate startDate) {
    public GitHubProjectV2IterationFieldConfigurationInput {
        requireNonNull(duration, "duration");
        iterations = ListUtils.copyOf(iterations, "iterations");
        requireNonNull(startDate, "startDate");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("duration", duration)
                .values("iterations", iterations, GitHubProjectV2Iteration::toVariable)
                .value("startDate", startDate, Object::toString)
                .build();
    }
}
