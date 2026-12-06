package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.time.LocalDate;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubProjectV2Iteration(
        Integer duration, @Nullable String id, LocalDate startDate, String title) {
    public GitHubProjectV2Iteration {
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
