package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryAffiliation;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositoryVisibility;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubStarOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicRelatedTopicsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicRelatedTopicsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicRepositoriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicRepositoriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicStargazersFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubTopicStargazersFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubTopicSelectorImpl implements GitHubTopicSelector {

    private static final String TYPE_BOOLEAN = "Boolean";
    private static final String PARAM_FILTER = "filter";
    private static final String FIRST = "first";

    private final Cursor cursor;

    GitHubTopicSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> relatedTopics(
            final GitHubTopicRelatedTopicsFilter filter, final Function<GitHubTopicSelector, R> selection) {
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredList(
                "relatedTopics",
                child -> selection.apply(new GitHubTopicSelectorImpl(child)),
                Argument.of(FIRST, "Int", filter.first()));
    }

    @Override
    public <R extends @Nullable Object> List<R> relatedTopics(final Function<GitHubTopicSelector, R> selection) {
        return relatedTopics(GitHubTopicRelatedTopicsFilterBuilder.builder().build(), selection);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging,
            final GitHubTopicRepositoriesFilter filter,
            final Function<GitHubRepositorySelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "repositories",
                child -> selection.apply(new GitHubRepositorySelectorImpl(child)),
                Argument.of(FIRST, "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "affiliations",
                        "[RepositoryAffiliation]",
                        filter.affiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("hasIssuesEnabled", TYPE_BOOLEAN, filter.hasIssuesEnabled()),
                Argument.of("isLocked", TYPE_BOOLEAN, filter.isLocked()),
                Argument.of("orderBy", "RepositoryOrder", filter.orderBy(), GitHubRepositoryOrder::toVariable),
                Argument.of(
                        "ownerAffiliations",
                        "[RepositoryAffiliation]",
                        filter.ownerAffiliations(),
                        GitHubRepositoryAffiliation::value),
                Argument.of("privacy", "RepositoryPrivacy", filter.privacy(), GitHubRepositoryPrivacy::value),
                Argument.of("sponsorableOnly", TYPE_BOOLEAN, filter.sponsorableOnly()),
                Argument.of(
                        "visibility", "RepositoryVisibility", filter.visibility(), GitHubRepositoryVisibility::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> repositories(
            final Paging paging, final Function<GitHubRepositorySelector, R> selection) {
        return repositories(
                paging, GitHubTopicRepositoriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public int stargazerCount() {
        return cursor.requiredScalar("stargazerCount", LeafType.INT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stargazers(
            final Paging paging,
            final GitHubTopicStargazersFilter filter,
            final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, PARAM_FILTER);
        return cursor.requiredPage(
                "stargazers",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of(FIRST, "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "StarOrder", filter.orderBy(), GitHubStarOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> stargazers(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        return stargazers(paging, GitHubTopicStargazersFilterBuilder.builder().build(), selection);
    }

    @Override
    public boolean viewerHasStarred() {
        return cursor.requiredScalar("viewerHasStarred", LeafType.BOOLEAN);
    }
}
