package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import org.jspecify.annotations.Nullable;

public interface GitHubCheckStepSelector {

    @Nullable Instant completedAt();

    @Nullable GitHubCheckConclusionState conclusion();

    @Nullable String externalId();

    String name();

    int number();

    @Nullable Integer secondsToCompletion();

    @Nullable Instant startedAt();

    GitHubCheckStatusState status();
}
