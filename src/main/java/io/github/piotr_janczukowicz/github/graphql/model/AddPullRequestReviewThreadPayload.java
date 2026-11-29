package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record AddPullRequestReviewThreadPayload(
        String body,
        @Nullable String clientMutationId,
        @Nullable Integer line,
        @Nullable String path,
        @Nullable String pullRequestId,
        @Nullable String pullRequestReviewId,
        @Nullable DiffSide side,
        @Nullable Integer startLine,
        @Nullable DiffSide startSide,
        @Nullable PullRequestReviewThreadSubjectType subjectType) {
    public AddPullRequestReviewThreadPayload {
        requireNonNull(body, "body");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("body", body)
                .value("clientMutationId", clientMutationId)
                .value("line", line)
                .value("path", path)
                .value("pullRequestId", pullRequestId)
                .value("pullRequestReviewId", pullRequestReviewId)
                .value("side", side, DiffSide::value)
                .value("startLine", startLine)
                .value("startSide", startSide, DiffSide::value)
                .value("subjectType", subjectType, PullRequestReviewThreadSubjectType::value)
                .build();
    }
}
