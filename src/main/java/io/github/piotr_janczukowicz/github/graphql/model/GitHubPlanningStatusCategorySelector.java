package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Experimental;
import org.jspecify.annotations.Nullable;

/** Experimental: it may change or disappear in any release, and may be switched off on an instance. */
@Experimental
public interface GitHubPlanningStatusCategorySelector {

    String key();

    String name();

    GitHubIssueState state();

    @Nullable GitHubIssueStateReason stateReason();
}
