package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateTeamsRepositoryPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> List<R> teams(Function<GitHubTeamSelector, R> selection);
}
