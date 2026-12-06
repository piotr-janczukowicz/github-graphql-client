package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2IterationFieldSelector {

    <R extends @Nullable Object> R configuration(
            Function<GitHubProjectV2IterationFieldConfigurationSelector, R> selection);

    Instant createdAt();

    GitHubProjectV2FieldType dataType();

    @Nullable Integer databaseId();

    String id();

    boolean isIssueField();

    String name();

    <R extends @Nullable Object> R project(Function<GitHubProjectV2Selector, R> selection);

    Instant updatedAt();
}
