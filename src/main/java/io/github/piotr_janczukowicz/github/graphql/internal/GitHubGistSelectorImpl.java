package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistCommentSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistFilesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistFilesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistForksFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistForksFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistStargazersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubGistStargazersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrder;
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

final class GitHubGistSelectorImpl implements GitHubGistSelector {

    private static final String TYPE_INT_NON_NULL = "Int!";
    private static final String TYPE_STRING = "String";
    private static final String PARAM_PAGING = "paging";
    private static final String FIRST = "first";
    private static final String AFTER = "after";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitHubGistSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> comments(
            final Paging paging, final Function<GitHubGistCommentSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        return cursor.requiredPage(
                "comments",
                child -> selection.apply(new GitHubGistCommentSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()));
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> files(
            final GitHubGistFilesFilter filter, final Function<GitHubGistFileSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.list(
                "files",
                child -> selection.apply(new GitHubGistFileSelectorImpl(child)),
                Argument.of("limit", "Int", filter.limit()),
                Argument.of("oid", "GitObjectID", filter.oid()));
    }

    @Override
    public <R extends @Nullable Object> List<R> files(final Function<GitHubGistFileSelector, R> selection) {
        return files(GitHubGistFilesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> forks(
            final Paging paging, final GitHubGistForksFilter filter, final Function<GitHubGistSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "forks",
                child -> selection.apply(new GitHubGistSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("orderBy", "GistOrder", filter.orderBy(), GitHubGistOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> forks(
            final Paging paging, final Function<GitHubGistSelector, R> selection) {
        return forks(paging, GitHubGistForksFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isFork() {
        return cursor.requiredScalar("isFork", LeafType.BOOLEAN);
    }

    @Override
    public boolean isPublic() {
        return cursor.requiredScalar("isPublic", LeafType.BOOLEAN);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R owner(final Function<GitHubRepositoryOwnerSelector, R> selection) {
        return cursor.object("owner", child -> selection.apply(new GitHubRepositoryOwnerSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant pushedAt() {
        return cursor.scalar("pushedAt", LeafType.INSTANT);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public int stargazerCount() {
        return cursor.requiredScalar("stargazerCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stargazers(
            final Paging paging,
            final GitHubGistStargazersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, PARAM_PAGING);
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "stargazers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, TYPE_INT_NON_NULL, paging.count()),
                Argument.of(AFTER, TYPE_STRING, paging.cursor()),
                Argument.of("orderBy", "StarOrder", filter.orderBy(), GitHubStarOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stargazers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return stargazers(paging, GitHubGistStargazersFilterBuilder.builder().build(), selection);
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
    public boolean viewerHasStarred() {
        return cursor.requiredScalar("viewerHasStarred", LeafType.BOOLEAN);
    }
}
