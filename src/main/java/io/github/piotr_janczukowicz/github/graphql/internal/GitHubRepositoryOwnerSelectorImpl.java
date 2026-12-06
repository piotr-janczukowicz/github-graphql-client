package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerAvatarUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerAvatarUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerRepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerRepositoryFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerRepositoryFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOwnerSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubRepositoryOwnerSelectorImpl implements GitHubRepositoryOwnerSelector {

    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_FILTER = "filter";

    private final Cursor cursor;

    GitHubRepositoryOwnerSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String avatarUrl(final GitHubRepositoryOwnerAvatarUrlFilter filter) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredScalar("avatarUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public String avatarUrl() {
        return avatarUrl(GitHubRepositoryOwnerAvatarUrlFilterBuilder.builder().build());
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String login() {
        return cursor.requiredScalar("login", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging,
            final GitHubRepositoryOwnerRepositoriesFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositories",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "affiliations",
                        "[RepositoryAffiliation]",
                        filter.affiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("hasIssuesEnabled", TYPE_BOOLEAN, filter.hasIssuesEnabled()),
                Argument.of("isArchived", TYPE_BOOLEAN, filter.isArchived()),
                Argument.of("isFork", TYPE_BOOLEAN, filter.isFork()),
                Argument.of("isLocked", TYPE_BOOLEAN, filter.isLocked()),
                Argument.of("orderBy", "RepositoryOrder", filter.orderBy(), GitHubRepositoryOrder::toVariable),
                Argument.of(
                        "ownerAffiliations",
                        "[RepositoryAffiliation]",
                        filter.ownerAffiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("privacy", "RepositoryPrivacy", filter.privacy(), GitHubRepositoryPrivacy::value),
                Argument.of(
                        "visibility", "RepositoryVisibility", filter.visibility(), GitHubRepositoryVisibility::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return repositories(
                paging, GitHubRepositoryOwnerRepositoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final String name,
            final GitHubRepositoryOwnerRepositoryFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(name, "name");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.object(
                "repository",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of("followRenames", TYPE_BOOLEAN, filter.followRenames()),
                Argument.of("name", "String!", name));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(
            final String name, final Function<GitHubRepositorySelector, R> selection) {
        return repository(
                name, GitHubRepositoryOwnerRepositoryFilterBuilder.builder().build(), selection);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public <S, R extends @Nullable Object> @Nullable R on(final Class<S> type, final Function<S, R> selection) {
        return Selectors.BRANCHES.on(cursor, GitHubRepositoryOwnerSelector.class, type, selection);
    }
}
