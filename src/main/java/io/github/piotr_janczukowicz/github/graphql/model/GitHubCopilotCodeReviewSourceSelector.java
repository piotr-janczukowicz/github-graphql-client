package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubCopilotCodeReviewSourceSelector {

    @Nullable String contributorId();

    GitHubCopilotCodeReviewSourceKind kind();

    String name();

    @Nullable String path();

    @Nullable String pluginName();

    @Nullable GitHubCopilotCodeReviewSourceScope scope();
}
