package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPushSelector {

    String id();

    @Nullable String nextSha();

    String permalink();

    @Nullable String previousSha();

    <R extends @Nullable Object> R pusher(Function<GitHubActorSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
