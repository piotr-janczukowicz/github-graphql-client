package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFieldsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueFilters;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueState;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeColor;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeIssuesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeIssuesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueTypeSelectorImpl implements GitHubIssueTypeSelector {

    private final Cursor cursor;

    GitHubIssueTypeSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubIssueTypeColor color() {
        return cursor.requiredScalar("color", LeafType.ofEnum(GitHubIssueTypeColor::of, GitHubIssueTypeColor.BLUE));
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isEnabled() {
        return cursor.requiredScalar("isEnabled", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public boolean isPrivate() {
        return cursor.requiredScalar("isPrivate", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final String repositoryId,
            final Paging paging,
            final GitHubIssueTypeIssuesFilter filter,
            final Function<GitHubIssueSelector, R> selection) {
        requireNonNull(repositoryId, "repositoryId");
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "issues",
                child -> selection.apply(new GitHubIssueSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("filterBy", "IssueFilters", filter.filterBy(), GitHubIssueFilters::toVariable),
                Argument.of("labels", "[String!]", filter.labels()),
                Argument.of("orderBy", "IssueOrder", filter.orderBy(), GitHubIssueOrder::toVariable),
                Argument.of("repositoryId", "ID!", repositoryId),
                Argument.of("states", "[IssueState!]", filter.states(), GitHubIssueState::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> issues(
            final String repositoryId, final Paging paging, final Function<GitHubIssueSelector, R> selection) {
        return issues(
                repositoryId,
                paging,
                GitHubIssueTypeIssuesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> pinnedFields(final Function<GitHubIssueFieldsSelector, R> selection) {
        return cursor.list("pinnedFields", child -> selection.apply(new GitHubIssueFieldsSelectorImpl(child)));
    }
}
