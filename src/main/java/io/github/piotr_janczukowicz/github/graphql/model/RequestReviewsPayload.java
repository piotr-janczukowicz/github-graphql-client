package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RequestReviewsPayload(
        @Nullable List<String> botIds,
        @Nullable String clientMutationId,
        String pullRequestId,
        @Nullable List<String> teamIds,
        @Nullable Boolean union,
        @Nullable List<String> userIds) {
    public RequestReviewsPayload {
        botIds = ListUtils.copy(botIds);
        requireNonNull(pullRequestId, "pullRequestId");
        teamIds = ListUtils.copy(teamIds);
        userIds = ListUtils.copy(userIds);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("botIds", botIds)
                .value("clientMutationId", clientMutationId)
                .value("pullRequestId", pullRequestId)
                .value("teamIds", teamIds)
                .value("union", union)
                .value("userIds", userIds)
                .build();
    }
}
