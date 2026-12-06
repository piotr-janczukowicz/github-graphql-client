package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubDependabotUpdateErrorSelector {

    String body();

    String errorType();

    String title();
}
