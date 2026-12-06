package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubBlobSelector {

    String abbreviatedOid();

    int byteSize();

    String commitResourcePath();

    String commitUrl();

    String id();

    @Nullable Boolean isBinary();

    boolean isTruncated();

    String oid();

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    @Nullable String text();
}
