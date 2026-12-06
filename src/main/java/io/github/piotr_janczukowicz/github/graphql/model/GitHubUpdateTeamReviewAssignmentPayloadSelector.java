package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateTeamReviewAssignmentPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R team(Function<GitHubTeamSelector, R> selection);
}
