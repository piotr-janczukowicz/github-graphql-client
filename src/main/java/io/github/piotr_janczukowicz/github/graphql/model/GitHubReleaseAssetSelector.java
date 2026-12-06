package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReleaseAssetSelector {

    String contentType();

    Instant createdAt();

    @Nullable String digest();

    int downloadCount();

    String downloadUrl();

    String id();

    String name();

    <R extends @Nullable Object> @Nullable R release(Function<GitHubReleaseSelector, R> selection);

    int size();

    Instant updatedAt();

    <R extends @Nullable Object> R uploadedBy(Function<GitHubUserSelector, R> selection);

    String url();
}
