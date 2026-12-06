package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitHubOrganizationMigrationSelector {

    Instant createdAt();

    @Nullable String databaseId();

    @Nullable String failureReason();

    String id();

    @Nullable Integer remainingRepositoriesCount();

    String sourceOrgName();

    String sourceOrgUrl();

    GitHubOrganizationMigrationState state();

    String targetOrgName();

    @Nullable Integer totalRepositoriesCount();
}
