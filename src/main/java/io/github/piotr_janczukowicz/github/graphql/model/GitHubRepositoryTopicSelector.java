package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryTopicSelector {

    String id();

    String resourcePath();

    <R extends @Nullable Object> R topic(Function<GitHubTopicSelector, R> selection);

    String url();
}
