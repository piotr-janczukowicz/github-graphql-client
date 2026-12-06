package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageFileOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageFileSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionFilesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionFilesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionStatisticsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubReleaseSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPackageVersionSelectorImpl implements GitHubPackageVersionSelector {

    private final Cursor cursor;

    GitHubPackageVersionSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public <R extends @Nullable Object> Connection<R> files(
            final Paging paging,
            final GitHubPackageVersionFilesFilter filter,
            final Function<GitHubPackageFileSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "files",
                child -> selection.apply(new GitHubPackageFileSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "PackageFileOrder", filter.orderBy(), GitHubPackageFileOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> files(
            final Paging paging, final Function<GitHubPackageFileSelector, R> selection) {
        return files(paging, GitHubPackageVersionFilesFilterBuilder.builder().build(), selection);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R packageValue(final Function<GitHubPackageSelector, R> selection) {
        return cursor.object("package", child -> selection.apply(new GitHubPackageSelectorImpl(child)));
    }

    @Override
    public @Nullable String platform() {
        return cursor.scalar("platform", LeafType.STRING);
    }

    @Override
    public boolean preRelease() {
        return cursor.requiredScalar("preRelease", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable String readme() {
        return cursor.scalar("readme", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R release(final Function<GitHubReleaseSelector, R> selection) {
        return cursor.object("release", child -> selection.apply(new GitHubReleaseSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statistics(
            final Function<GitHubPackageVersionStatisticsSelector, R> selection) {
        return cursor.object(
                "statistics", child -> selection.apply(new GitHubPackageVersionStatisticsSelectorImpl(child)));
    }

    @Override
    public @Nullable String summary() {
        return cursor.scalar("summary", LeafType.STRING);
    }

    @Override
    public String version() {
        return cursor.requiredScalar("version", LeafType.STRING);
    }
}
