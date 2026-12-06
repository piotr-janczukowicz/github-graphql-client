package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphDependencySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDependencyGraphDependencySelectorImpl implements GitHubDependencyGraphDependencySelector {

    private final Cursor cursor;

    GitHubDependencyGraphDependencySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean hasDependencies() {
        return cursor.requiredScalar("hasDependencies", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public String packageLabel() {
        return cursor.requiredScalar("packageLabel", LeafType.STRING);
    }

    @Override
    public @Nullable String packageManager() {
        return cursor.scalar("packageManager", LeafType.STRING);
    }

    @Override
    public String packageName() {
        return cursor.requiredScalar("packageName", LeafType.STRING);
    }

    @Override
    public @Nullable String packageUrl() {
        return cursor.scalar("packageUrl", LeafType.STRING);
    }

    @Override
    public String relationship() {
        return cursor.requiredScalar("relationship", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public String requirements() {
        return cursor.requiredScalar("requirements", LeafType.STRING);
    }
}
