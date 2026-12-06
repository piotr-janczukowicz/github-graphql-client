package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSavedReplySelector {

    String body();

    String bodyHTML();

    @Nullable Integer databaseId();

    String id();

    String title();

    <R extends @Nullable Object> @Nullable R user(Function<GitHubActorSelector, R> selection);
}
