package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubReleaseSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitHubUserSelector, R> selection);

    Instant createdAt();

    @Nullable Integer databaseId();

    @Nullable String description();

    @Nullable String descriptionHTML();

    String id();

    boolean immutable();

    boolean isDraft();

    boolean isLatest();

    boolean isPrerelease();

    <R extends @Nullable Object> Connection<R> mentions(Paging paging, Function<GitHubUserSelector, R> selection);

    @Nullable String name();

    @Nullable Instant publishedAt();

    <R extends @Nullable Object> List<R> reactionGroups(Function<GitHubReactionGroupSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(
            Paging paging, GitHubReleaseReactionsFilter filter, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reactions(Paging paging, Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> Connection<R> releaseAssets(
            Paging paging, GitHubReleaseReleaseAssetsFilter filter, Function<GitHubReleaseAssetSelector, R> selection);

    <R extends @Nullable Object> Connection<R> releaseAssets(
            Paging paging, Function<GitHubReleaseAssetSelector, R> selection);

    <R extends @Nullable Object> R repository(Function<GitHubRepositorySelector, R> selection);

    String resourcePath();

    @Nullable String shortDescriptionHTML(GitHubReleaseShortDescriptionHTMLFilter filter);

    @Nullable String shortDescriptionHTML();

    <R extends @Nullable Object> @Nullable R tag(Function<GitHubRefSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tagCommit(Function<GitHubCommitSelector, R> selection);

    String tagName();

    Instant updatedAt();

    String url();

    boolean viewerCanReact();
}
