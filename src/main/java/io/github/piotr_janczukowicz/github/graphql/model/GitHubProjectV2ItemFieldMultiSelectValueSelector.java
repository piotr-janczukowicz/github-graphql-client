package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ItemFieldMultiSelectValueSelector {

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    @Nullable Integer databaseId();

    <R extends @Nullable Object> R field(Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    String id();

    <R extends @Nullable Object> R item(Function<GitHubProjectV2ItemSelector, R> selection);

    <R extends @Nullable Object> List<R> options(Function<GitHubProjectV2MultiSelectFieldOptionSelector, R> selection);

    Instant updatedAt();

    String value();
}
