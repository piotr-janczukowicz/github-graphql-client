package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPackageVersionSelector {

    <R extends @Nullable Object> Connection<R> files(
            Paging paging, GitHubPackageVersionFilesFilter filter, Function<GitHubPackageFileSelector, R> selection);

    <R extends @Nullable Object> Connection<R> files(Paging paging, Function<GitHubPackageFileSelector, R> selection);

    String id();

    <R extends @Nullable Object> @Nullable R packageValue(Function<GitHubPackageSelector, R> selection);

    @Nullable String platform();

    boolean preRelease();

    @Nullable String readme();

    <R extends @Nullable Object> @Nullable R release(Function<GitHubReleaseSelector, R> selection);

    <R extends @Nullable Object> @Nullable R statistics(Function<GitHubPackageVersionStatisticsSelector, R> selection);

    @Nullable String summary();

    String version();
}
