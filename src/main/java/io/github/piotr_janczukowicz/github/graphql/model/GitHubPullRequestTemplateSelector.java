package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPullRequestTemplateSelector {

    @Nullable String body();

    @Nullable String filename();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
