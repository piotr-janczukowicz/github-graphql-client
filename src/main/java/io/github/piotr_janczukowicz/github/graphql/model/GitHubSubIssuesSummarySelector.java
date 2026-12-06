package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubSubIssuesSummarySelector {

    int completed();

    int percentCompleted();

    int total();
}
