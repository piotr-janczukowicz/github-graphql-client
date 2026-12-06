package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRenamedTitleEventSelector {

    <R extends @Nullable Object> @Nullable R actor(Function<GitHubActorSelector, R> selection);

    Instant createdAt();

    String currentTitle();

    String id();

    String previousTitle();

    <R extends @Nullable Object> R subject(Function<GitHubRenamedTitleSubjectSelector, R> selection);
}
