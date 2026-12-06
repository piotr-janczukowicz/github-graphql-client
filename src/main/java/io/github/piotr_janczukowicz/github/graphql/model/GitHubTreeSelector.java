package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubTreeSelector {

    String abbreviatedOid();

    String commitResourcePath();

    String commitUrl();

    <R extends @Nullable Object> List<R> entries(Function<GitHubTreeEntrySelector, R> selection);

    String id();

    String oid();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);
}
