package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueTemplateSelector {

    @Nullable String about();

    <R extends @Nullable Object> Connection<R> assignees(Paging paging, Function<GitHubUserSelector, R> selection);

    @Nullable String body();

    String filename();

    <R extends @Nullable Object> Connection<R> labels(
            Paging paging, GitHubIssueTemplateLabelsFilter filter, Function<GitHubLabelSelector, R> selection);

    <R extends @Nullable Object> Connection<R> labels(Paging paging, Function<GitHubLabelSelector, R> selection);

    String name();

    @Nullable String title();

    <R extends @Nullable Object> @Nullable R type(Function<GitHubIssueTypeSelector, R> selection);
}
