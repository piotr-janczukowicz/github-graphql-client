package io.github.piotr_janczukowicz.github.graphql.model;

import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubWorkflowRunFileSelector {

    String id();

    String path();

    String repositoryFileUrl();

    String repositoryName();

    String resourcePath();

    <R extends @Nullable Object> R run(Function<GitHubWorkflowRunSelector, R> selection);

    String url();

    boolean viewerCanPushRepository();

    boolean viewerCanReadRepository();
}
