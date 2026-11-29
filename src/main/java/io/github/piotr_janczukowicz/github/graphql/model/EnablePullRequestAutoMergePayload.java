package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record EnablePullRequestAutoMergePayload(
        @Nullable String authorEmail,
        @Nullable String clientMutationId,
        @Nullable String commitBody,
        @Nullable String commitHeadline,
        @Nullable String expectedHeadOid,
        @Nullable Boolean includeStack,
        @Nullable PullRequestMergeMethod mergeMethod,
        String pullRequestId) {
    public EnablePullRequestAutoMergePayload {
        requireNonNull(pullRequestId, "pullRequestId");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("authorEmail", authorEmail)
                .value("clientMutationId", clientMutationId)
                .value("commitBody", commitBody)
                .value("commitHeadline", commitHeadline)
                .value("expectedHeadOid", expectedHeadOid)
                .value("includeStack", includeStack)
                .value("mergeMethod", mergeMethod, PullRequestMergeMethod::value)
                .value("pullRequestId", pullRequestId)
                .build();
    }
}
