package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubDependencyGraphManifestSelector {

    String blobPath();

    <R extends @Nullable Object> Connection<R> dependencies(
            Paging paging, Function<GitHubDependencyGraphDependencySelector, R> selection);

    @Nullable Integer dependenciesCount();

    boolean exceedsMaxSize();

    String filename();

    String id();

    boolean parseable();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
