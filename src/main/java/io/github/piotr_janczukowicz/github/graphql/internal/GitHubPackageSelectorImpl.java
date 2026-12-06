package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageStatisticsSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageType;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubPackageVersionsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubRepositorySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubPackageSelectorImpl implements GitHubPackageSelector {
    private static final String PARAM_VERSION = "version";

    private final Cursor cursor;

    GitHubPackageSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R latestVersion(
            final Function<GitHubPackageVersionSelector, R> selection) {
        return cursor.object("latestVersion", child -> selection.apply(new GitHubPackageVersionSelectorImpl(child)));
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public GitHubPackageType packageType() {
        return cursor.requiredScalar("packageType", LeafType.ofEnum(GitHubPackageType::of, GitHubPackageType.DEBIAN));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R repository(final Function<GitHubRepositorySelector, R> selection) {
        return cursor.object("repository", child -> selection.apply(new GitHubRepositorySelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R statistics(
            final Function<GitHubPackageStatisticsSelector, R> selection) {
        return cursor.object("statistics", child -> selection.apply(new GitHubPackageStatisticsSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R version(
            final String version, final Function<GitHubPackageVersionSelector, R> selection) {
        requireNonNull(version, PARAM_VERSION);
        return cursor.object(
                PARAM_VERSION,
                child -> selection.apply(new GitHubPackageVersionSelectorImpl(child)),
                Argument.of(PARAM_VERSION, "String!", version));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging,
            final GitHubPackageVersionsFilter filter,
            final Function<GitHubPackageVersionSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "versions",
                child -> selection.apply(new GitHubPackageVersionSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("orderBy", "PackageVersionOrder", filter.orderBy(), GitHubPackageVersionOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> versions(
            final Paging paging, final Function<GitHubPackageVersionSelector, R> selection) {
        return versions(paging, GitHubPackageVersionsFilterBuilder.builder().build(), selection);
    }
}
