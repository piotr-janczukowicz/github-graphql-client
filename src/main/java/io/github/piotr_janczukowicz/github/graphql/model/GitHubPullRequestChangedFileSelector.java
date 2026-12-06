package io.github.piotr_janczukowicz.github.graphql.model;

public interface GitHubPullRequestChangedFileSelector {

    int additions();

    GitHubPatchStatus changeType();

    int deletions();

    String path();

    GitHubFileViewedState viewerViewedState();
}
