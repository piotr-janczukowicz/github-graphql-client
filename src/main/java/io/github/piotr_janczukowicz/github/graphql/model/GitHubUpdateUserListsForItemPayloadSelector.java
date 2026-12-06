package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateUserListsForItemPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R item(Function<GitHubUserListItemsSelector, R> selection);

    <R extends @Nullable Object> List<R> lists(Function<GitHubUserListSelector, R> selection);

    <R extends @Nullable Object> @Nullable R user(Function<GitHubUserSelector, R> selection);
}
