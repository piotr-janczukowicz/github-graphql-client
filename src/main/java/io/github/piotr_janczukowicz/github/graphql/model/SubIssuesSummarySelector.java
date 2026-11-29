package io.github.piotr_janczukowicz.github.graphql.model;

public interface SubIssuesSummarySelector {

    int completed();

    int percentCompleted();

    int total();
}
