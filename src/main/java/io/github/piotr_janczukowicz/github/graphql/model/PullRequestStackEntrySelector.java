package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface PullRequestStackEntrySelector {

    String id();

    int position();

    <R> @Nullable R pullRequest(Function<PullRequestSelector, R> selection);

    <R> @Nullable R stack(Function<PullRequestStackSelector, R> selection);
}
