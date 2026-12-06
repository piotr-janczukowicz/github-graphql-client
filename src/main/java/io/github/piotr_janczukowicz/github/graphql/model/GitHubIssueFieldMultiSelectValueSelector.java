package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueFieldMultiSelectValueSelector {

    <R extends @Nullable Object> @Nullable R field(Function<GitHubIssueFieldsSelector, R> selection);

    String id();

    <R extends @Nullable Object> List<R> options(Function<GitHubIssueFieldSingleSelectOptionSelector, R> selection);

    @Nullable String value();
}
