package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubBlameRangeSelector {

    int age();

    <R extends @Nullable Object> R commit(Function<GitHubCommitSelector, R> selection);

    int endingLine();

    int startingLine();
}
