package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubLinkedBranchSelector {

    String id();

    <R extends @Nullable Object> @Nullable R ref(Function<GitHubRefSelector, R> selection);
}
