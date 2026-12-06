package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueFieldDateValueSelector {

    <R extends @Nullable Object> @Nullable R field(Function<GitHubIssueFieldsSelector, R> selection);

    String id();

    String value();
}
