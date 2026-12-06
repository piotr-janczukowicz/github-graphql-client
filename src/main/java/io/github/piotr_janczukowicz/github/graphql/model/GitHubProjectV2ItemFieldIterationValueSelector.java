package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.time.LocalDate;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ItemFieldIterationValueSelector {

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    @Nullable Integer databaseId();

    int duration();

    <R extends @Nullable Object> R field(Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    String id();

    <R extends @Nullable Object> R item(Function<GitHubProjectV2ItemSelector, R> selection);

    String iterationId();

    LocalDate startDate();

    String title();

    String titleHTML();

    Instant updatedAt();
}
