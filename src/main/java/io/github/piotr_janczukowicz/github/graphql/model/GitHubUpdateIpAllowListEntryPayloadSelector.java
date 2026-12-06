package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubUpdateIpAllowListEntryPayloadSelector {

    @Nullable String clientMutationId();

    <R extends @Nullable Object> @Nullable R ipAllowListEntry(Function<GitHubIpAllowListEntrySelector, R> selection);
}
