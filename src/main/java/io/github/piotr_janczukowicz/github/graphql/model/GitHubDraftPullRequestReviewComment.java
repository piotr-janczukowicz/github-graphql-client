package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubDraftPullRequestReviewComment(String body, String path, Integer position) {
    public GitHubDraftPullRequestReviewComment {
        requireNonNull(body, "body");
        requireNonNull(path, "path");
        requireNonNull(position, "position");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("path", path)
                .value("position", position)
                .build();
    }
}
