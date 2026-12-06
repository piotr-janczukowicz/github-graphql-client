package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubProjectV2Filters(@Nullable GitHubProjectV2State state) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("state", state, GitHubProjectV2State::value)
                .build();
    }
}
