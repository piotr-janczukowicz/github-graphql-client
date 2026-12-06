package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCommitSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionContent;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionGroupSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReactionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRefSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseAssetSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseReactionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseReactionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseReleaseAssetsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseReleaseAssetsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseShortDescriptionHTMLFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseShortDescriptionHTMLFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubReleaseSelectorImpl implements GitHubReleaseSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitHubReleaseSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> @Nullable R author(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("author", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public @Nullable String descriptionHTML() {
        return cursor.scalar("descriptionHTML", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean immutable() {
        return cursor.requiredScalar("immutable", LeafType.BOOLEAN);
    }

    @Override
    public boolean isDraft() {
        return cursor.requiredScalar("isDraft", LeafType.BOOLEAN);
    }

    @Override
    public boolean isLatest() {
        return cursor.requiredScalar("isLatest", LeafType.BOOLEAN);
    }

    @Override
    public boolean isPrerelease() {
        return cursor.requiredScalar("isPrerelease", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> mentions(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.page(
                "mentions",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable String name() {
        return cursor.scalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable Instant publishedAt() {
        return cursor.scalar("publishedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> reactionGroups(
            final Function<GitHubReactionGroupSelector, R> selection) {
        return cursor.list("reactionGroups", child -> selection.apply(new GitHubReactionGroupSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging,
            final GitHubReleaseReactionsFilter filter,
            final Function<GitHubReactionSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "reactions",
                child -> selection.apply(new GitHubReactionSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("content", "ReactionContent", filter.content(), GitHubReactionContent::value),
                Argument.of("orderBy", "ReactionOrder", filter.orderBy(), GitHubReactionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> reactions(
            final Paging paging, final Function<GitHubReactionSelector, R> selection) {
        return reactions(paging, GitHubReleaseReactionsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> releaseAssets(
            final Paging paging,
            final GitHubReleaseReleaseAssetsFilter filter,
            final Function<GitHubReleaseAssetSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "releaseAssets",
                child -> selection.apply(new GitHubReleaseAssetSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("name", TYPE_STRING, filter.name()));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> releaseAssets(
            final Paging paging, final Function<GitHubReleaseAssetSelector, R> selection) {
        return releaseAssets(
                paging, GitHubReleaseReleaseAssetsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public @Nullable String shortDescriptionHTML(final GitHubReleaseShortDescriptionHTMLFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.scalar("shortDescriptionHTML", LeafType.STRING, Argument.of("limit", "Int", filter.limit()));
    }

    @Override
    public @Nullable String shortDescriptionHTML() {
        return shortDescriptionHTML(
                GitHubReleaseShortDescriptionHTMLFilterBuilder.builder().build());
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tag(final Function<GitHubRefSelector, R> selection) {
        return cursor.object("tag", child -> selection.apply(new GitHubRefSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tagCommit(final Function<GitHubCommitSelector, R> selection) {
        return cursor.object("tagCommit", child -> selection.apply(new GitHubCommitSelectorImpl(child)));
    }

    @Override
    public String tagName() {
        return cursor.requiredScalar("tagName", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public boolean viewerCanReact() {
        return cursor.requiredScalar("viewerCanReact", LeafType.BOOLEAN);
    }
}
