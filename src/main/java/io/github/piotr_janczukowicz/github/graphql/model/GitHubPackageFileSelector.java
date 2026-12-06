package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPackageFileSelector {

    String id();

    @Nullable String md5();

    String name();

    <R extends @Nullable Object> @Nullable R packageVersion(Function<GitHubPackageVersionSelector, R> selection);

    @Nullable String sha1();

    @Nullable String sha256();

    @Nullable Integer size();

    Instant updatedAt();

    @Nullable String url();
}
