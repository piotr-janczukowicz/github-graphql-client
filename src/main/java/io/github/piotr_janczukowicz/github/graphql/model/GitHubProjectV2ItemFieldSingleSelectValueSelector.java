package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubProjectV2ItemFieldSingleSelectValueSelector {

    GitHubProjectV2SingleSelectFieldOptionColor color();

    Instant createdAt();

    <R extends @Nullable Object> @Nullable R creator(Function<GitHubActorSelector, R> selection);

    @Nullable Integer databaseId();

    @Nullable String description();

    @Nullable String descriptionHTML();

    <R extends @Nullable Object> R field(Function<GitHubProjectV2FieldConfigurationSelector, R> selection);

    String id();

    <R extends @Nullable Object> R item(Function<GitHubProjectV2ItemSelector, R> selection);

    @Nullable String name();

    @Nullable String nameHTML();

    @Nullable String optionId();

    Instant updatedAt();
}
