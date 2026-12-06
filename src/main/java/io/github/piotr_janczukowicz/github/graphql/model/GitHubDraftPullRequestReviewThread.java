package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDraftPullRequestReviewThread(
        String body,
        @Nullable Integer line,
        @Nullable String path,
        @Nullable GitHubDiffSide side,
        @Nullable Integer startLine,
        @Nullable GitHubDiffSide startSide) {
    public GitHubDraftPullRequestReviewThread {
        requireNonNull(body, "body");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("line", line)
                .value("path", path)
                .value("side", side, GitHubDiffSide::value)
                .value("startLine", startLine)
                .value("startSide", startSide, GitHubDiffSide::value)
                .build();
    }
}
