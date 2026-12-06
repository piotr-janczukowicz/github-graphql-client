package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ItemFieldDateValueSelector {

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    @Nullable Integer databaseId();

    @Nullable LocalDate date();

    <R extends @Nullable Object> R field(Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    String id();

    <R extends @Nullable Object> R item(Function<GitHubProjectV2ItemSelector, R> selection);

    Instant updatedAt();
}
