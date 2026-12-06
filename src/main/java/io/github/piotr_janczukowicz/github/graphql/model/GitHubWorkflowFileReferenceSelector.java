package io.github.piotr_janczukowicz.github.graphql.model;

import org.jspecify.annotations.Nullable;

public interface GitHubWorkflowFileReferenceSelector {

    String path();

    @Nullable String ref();

    int repositoryId();

    @Nullable String sha();
}
