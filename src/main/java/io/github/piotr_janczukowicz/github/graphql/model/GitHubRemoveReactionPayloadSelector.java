package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRemoveReactionPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R reaction(Function<GitHubReactionSelector, R> selection);

    <R extends @Nullable Object> List<R> reactionGroups(Function<GitHubReactionGroupSelector, R> selection);

    <R extends @Nullable Object> @Nullable R subject(Function<GitHubReactableSelector, R> selection);
}
