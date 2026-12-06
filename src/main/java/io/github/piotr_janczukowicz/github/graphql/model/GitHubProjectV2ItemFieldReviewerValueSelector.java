package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ItemFieldReviewerValueSelector {

    <R extends @Nullable Object> R field(Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    <R extends @Nullable Object> Connection<R> reviewers(
            Paging paging, Function<GitHubRequestedReviewerSelector, R> selection);
}
