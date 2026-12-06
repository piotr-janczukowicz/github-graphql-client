package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryInteractionAbilitySelector {

    @Nullable Instant expiresAt();

    GitHubRepositoryInteractionLimit limit();

    GitHubRepositoryInteractionLimitOrigin origin();
}
