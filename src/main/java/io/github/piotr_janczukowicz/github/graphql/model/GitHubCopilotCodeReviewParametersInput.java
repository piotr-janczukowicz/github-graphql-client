package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCopilotCodeReviewParametersInput(
        @Nullable Boolean reviewDraftPullRequests, @Nullable Boolean reviewOnPush) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("reviewDraftPullRequests", reviewDraftPullRequests)
                .value("reviewOnPush", reviewOnPush)
                .build();
    }
}
