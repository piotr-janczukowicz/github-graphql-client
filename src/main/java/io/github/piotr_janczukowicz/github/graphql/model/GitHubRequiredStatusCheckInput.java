package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubRequiredStatusCheckInput(@Nullable String appId, String context) {
    public GitHubRequiredStatusCheckInput {
        requireNonNull(context, "context");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("appId", appId)
                .value("context", context)
                .build();
    }
}
