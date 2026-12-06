package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubCopilotCodeReviewSourceSelector {

    GitHubCopilotCodeReviewSourceKind kind();

    String name();

    @Nullable String path();
}
