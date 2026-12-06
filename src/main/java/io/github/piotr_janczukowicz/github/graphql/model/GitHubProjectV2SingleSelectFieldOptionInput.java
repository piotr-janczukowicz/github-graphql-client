package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubProjectV2SingleSelectFieldOptionInput(
        GitHubProjectV2SingleSelectFieldOptionColor color,
        String description,
        @Nullable String id,
        String name) {
    public GitHubProjectV2SingleSelectFieldOptionInput {
        requireNonNull(color, "color");
        requireNonNull(description, "description");
        requireNonNull(name, "name");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("color", color, GitHubProjectV2SingleSelectFieldOptionColor::value)
                .value("description", description)
                .value("id", id)
                .value("name", name)
                .build();
    }
}
