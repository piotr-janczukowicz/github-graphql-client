package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record ProjectV2Iteration(Integer duration, @Nullable String id, LocalDate startDate, String title) {
    public ProjectV2Iteration {
        requireNonNull(duration, "duration");
        requireNonNull(startDate, "startDate");
        requireNonNull(title, "title");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("duration", duration)
                .value("id", id)
                .value("startDate", startDate, Object::toString)
                .value("title", title)
                .build();
    }
}
