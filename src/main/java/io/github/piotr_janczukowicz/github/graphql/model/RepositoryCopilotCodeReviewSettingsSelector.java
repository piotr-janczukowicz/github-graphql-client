package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.List;
import java.util.function.Function;

public interface RepositoryCopilotCodeReviewSettingsSelector {

    List<CopilotCodeReviewEffortLevel> availableReviewEfforts();

    boolean crossRepoContextEnabled();

    boolean customInstructionsEnabled();

    boolean mcpEnabled();

    <R> R reviewEffort(Function<RepositoryCopilotCodeReviewEffortSelector, R> selection);

    CopilotCodeReviewSeverityFilter severityFilter();
}
