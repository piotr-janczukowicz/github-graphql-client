package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubPackageSelector {

    String id();

    <R extends @Nullable Object> @Nullable R latestVersion(Function<GitHubPackageVersionSelector, R> selection);

    String name();

    GitHubPackageType packageType();

    <R extends @Nullable Object> @Nullable R repository(Function<GitHubRepositorySelector, R> selection);

    <R extends @Nullable Object> @Nullable R statistics(Function<GitHubPackageStatisticsSelector, R> selection);

    <R extends @Nullable Object> @Nullable R version(
            String version, Function<GitHubPackageVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, GitHubPackageVersionsFilter filter, Function<GitHubPackageVersionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> versions(
            Paging paging, Function<GitHubPackageVersionSelector, R> selection);
}
