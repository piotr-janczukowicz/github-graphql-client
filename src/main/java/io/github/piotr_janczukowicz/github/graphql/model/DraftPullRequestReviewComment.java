package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record DraftPullRequestReviewComment(String body, String path, Integer position) {
    public DraftPullRequestReviewComment {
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
