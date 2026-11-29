package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record DraftPullRequestReviewThread(
        String body,
        @Nullable Integer line,
        @Nullable String path,
        @Nullable DiffSide side,
        @Nullable Integer startLine,
        @Nullable DiffSide startSide) {
    public DraftPullRequestReviewThread {
        requireNonNull(body, "body");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("line", line)
                .value("path", path)
                .value("side", side, DiffSide::value)
                .value("startLine", startLine)
                .value("startSide", startSide, DiffSide::value)
                .build();
    }
}
