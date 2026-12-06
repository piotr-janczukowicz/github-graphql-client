package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubWorkflowRunSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubWorkflowRunFileSelectorImpl implements GitHubWorkflowRunFileSelector {

    private final Cursor cursor;

    GitHubWorkflowRunFileSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public String path() {
        return cursor.requiredScalar("path", LeafType.STRING);
    }

    @Override
    public String repositoryFileUrl() {
        return cursor.requiredScalar("repositoryFileUrl", LeafType.STRING);
    }

    @Override
    public String repositoryName() {
        return cursor.requiredScalar("repositoryName", LeafType.STRING);
    }

    @Override
    public String resourcePath() {
        return cursor.requiredScalar("resourcePath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> R run(final Function<GitHubWorkflowRunSelector, R> selection) {
        return cursor.requiredObject("run", child -> selection.apply(new GitHubWorkflowRunSelectorImpl(child)));
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }

    @Override
    public boolean viewerCanPushRepository() {
        return cursor.requiredScalar("viewerCanPushRepository", LeafType.BOOLEAN);
    }

    @Override
    public boolean viewerCanReadRepository() {
        return cursor.requiredScalar("viewerCanReadRepository", LeafType.BOOLEAN);
    }
}
