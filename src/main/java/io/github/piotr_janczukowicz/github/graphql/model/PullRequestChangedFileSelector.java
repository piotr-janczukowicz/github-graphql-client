package io.github.piotr_janczukowicz.github.graphql.model;

public interface PullRequestChangedFileSelector {

    int additions();

    PatchStatus changeType();

    int deletions();

    String path();

    FileViewedState viewerViewedState();
}
