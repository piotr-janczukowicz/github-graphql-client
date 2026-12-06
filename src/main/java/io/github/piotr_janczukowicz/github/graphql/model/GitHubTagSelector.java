package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubTagSelector {

    String abbreviatedOid();

    String commitResourcePath();

    String commitUrl();

    String id();

    @Nullable String message();

    String name();

    String oid();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R tagger(Function<GitHubGitActorSelector, R> selection);

    <R extends @Nullable Object> R target(Function<GitHubGitObjectSelector, R> selection);
}
