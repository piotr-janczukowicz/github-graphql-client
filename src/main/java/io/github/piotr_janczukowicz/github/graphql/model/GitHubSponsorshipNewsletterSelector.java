package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorshipNewsletterSelector {

    <R extends @Nullable Object> @Nullable R author(Function<GitHubUserSelector, R> selection);

    String body();

    Instant createdAt();

    String id();

    boolean isPublished();

    <R extends @Nullable Object> R sponsorable(Function<GitHubSponsorableSelector, R> selection);

    String subject();

    Instant updatedAt();
}
