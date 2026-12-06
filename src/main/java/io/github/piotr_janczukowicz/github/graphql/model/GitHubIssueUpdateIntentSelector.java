package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubIssueUpdateIntentSelector {

    @Nullable GitHubIssueEventConfidenceLevel confidence();

    @Nullable Integer databaseId();

    @Nullable String intentId();

    @Nullable String rationale();
}
