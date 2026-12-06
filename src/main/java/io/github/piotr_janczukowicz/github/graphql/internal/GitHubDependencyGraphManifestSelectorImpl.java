package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphDependencySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubDependencyGraphManifestSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubDependencyGraphManifestSelectorImpl implements GitHubDependencyGraphManifestSelector {

    private final Cursor cursor;

    GitHubDependencyGraphManifestSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String blobPath() {
        return cursor.requiredScalar("blobPath", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> dependencies(
            final Paging paging, final Function<GitHubDependencyGraphDependencySelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.page(
                "dependencies",
                child -> selection.apply(new GitHubDependencyGraphDependencySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()));
    }

    @Override
    public @Nullable Integer dependenciesCount() {
        return cursor.scalar("dependenciesCount", LeafType.INT);
    }

    @Override
    public boolean exceedsMaxSize() {
        return cursor.requiredScalar("exceedsMaxSize", LeafType.BOOLEAN);
    }

    @Override
    public String filename() {
        return cursor.requiredScalar("filename", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean parseable() {
        return cursor.requiredScalar("parseable", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.requiredObject("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }
}
