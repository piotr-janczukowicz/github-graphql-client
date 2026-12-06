package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTemplateLabelsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTemplateLabelsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTemplateSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIssueTypeSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubLabelSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubIssueTemplateSelectorImpl implements GitHubIssueTemplateSelector {

    private final Cursor cursor;

    GitHubIssueTemplateSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String about() {
        return cursor.scalar("about", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> assignees(
            final Paging paging, final Function<GitHubUserSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "assignees",
                child -> selection.apply(new GitHubUserSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable String body() {
        return cursor.scalar("body", LeafType.STRING);
    }

    @Override
    public String filename() {
        return cursor.requiredScalar("filename", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging,
            final GitHubIssueTemplateLabelsFilter filter,
            final Function<GitHubLabelSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.page(
                "labels",
                child -> selection.apply(new GitHubLabelSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "LabelOrder", filter.orderBy(), GitHubLabelOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> labels(
            final Paging paging, final Function<GitHubLabelSelector, R> selection) {
        return labels(paging, GitHubIssueTemplateLabelsFilterBuilder.builder().build(), selection);
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public @Nullable String title() {
        return cursor.scalar("title", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R type(final Function<GitHubIssueTypeSelector, R> selection) {
        return cursor.object("type", child -> selection.apply(new GitHubIssueTypeSelectorImpl(child)));
    }
}
