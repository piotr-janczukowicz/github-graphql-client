package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubRepositoryCopilotCodeReviewSettingsSelector {

    List<GitHubCopilotCodeReviewEffortLevel> availableReviewEfforts();

    boolean crossRepoContextEnabled();

    boolean customInstructionsEnabled();

    boolean mcpEnabled();

    <R extends @Nullable Object> R reviewEffort(Function<GitHubRepositoryCopilotCodeReviewEffortSelector, R> selection);

    GitHubCopilotCodeReviewSeverityFilter severityFilter();
}
