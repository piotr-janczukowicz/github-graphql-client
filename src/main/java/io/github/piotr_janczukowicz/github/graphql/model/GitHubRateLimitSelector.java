package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;

public interface GitHubRateLimitSelector {

    int cost();

    int limit();

    int nodeCount();

    int remaining();

    Instant resetAt();

    int used();
}
