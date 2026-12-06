package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryCopilotCodeReviewEffortSelector {

    @Nullable GitHubCopilotCodeReviewEffortLevel configured();

    GitHubCopilotCodeReviewEffortLevel effective();
}
