package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorAndLifetimeValueSelector {

    int amountInCents();

    String formattedAmount();

    <R extends @Nullable Object> R sponsor(Function<GitHubSponsorableSelector, R> selection);

    <R extends @Nullable Object> R sponsorable(Function<GitHubSponsorableSelector, R> selection);
}
