package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubIpAllowListEntrySelector {

    String allowListValue();

    Instant createdAt();

    String id();

    boolean isActive();

    @Nullable String name();

    <R extends @Nullable Object> R owner(Function<GitHubIpAllowListOwnerSelector, R> selection);

    Instant updatedAt();
}
