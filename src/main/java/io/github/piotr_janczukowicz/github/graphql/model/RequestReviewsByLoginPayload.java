package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record RequestReviewsByLoginPayload(
        @Nullable List<String> botLogins,
        @Nullable String clientMutationId,
        String pullRequestId,
        @Nullable List<String> teamSlugs,
        @Nullable Boolean union,
        @Nullable List<String> userLogins) {
    public RequestReviewsByLoginPayload {
        botLogins = ListUtils.copy(botLogins);
        requireNonNull(pullRequestId, "pullRequestId");
        teamSlugs = ListUtils.copy(teamSlugs);
        userLogins = ListUtils.copy(userLogins);
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("botLogins", botLogins)
                .value("clientMutationId", clientMutationId)
                .value("pullRequestId", pullRequestId)
                .value("teamSlugs", teamSlugs)
                .value("union", union)
                .value("userLogins", userLogins)
                .build();
    }
}
