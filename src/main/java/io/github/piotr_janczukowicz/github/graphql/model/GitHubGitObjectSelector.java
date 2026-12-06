package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubGitObjectSelector {

    String abbreviatedOid();

    String commitResourcePath();

    String commitUrl();

    String id();

    String oid();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    <S, R extends @Nullable Object> @Nullable R on(Class<S> type, Function<S, R> selection);
}
