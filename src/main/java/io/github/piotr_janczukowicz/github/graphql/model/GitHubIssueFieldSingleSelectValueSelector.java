package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIssueFieldSingleSelectValueSelector {

    GitHubIssueFieldSingleSelectOptionColor color();

    @Nullable String description();

    <R extends @Nullable Object> @Nullable R field(Function<GitHubIssueFieldsSelector, R> selection);

    String id();

    String name();

    @Nullable String optionId();

    String value();
}
