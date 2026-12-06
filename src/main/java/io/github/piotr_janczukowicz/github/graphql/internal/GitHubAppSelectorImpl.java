package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppIpAllowListEntriesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppIpAllowListEntriesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppLogoUrlFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppLogoUrlFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubAppSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntryOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubIpAllowListEntrySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubAppSelectorImpl implements GitHubAppSelector {

    private final Cursor cursor;

    GitHubAppSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public @Nullable String clientId() {
        return cursor.scalar("clientId", LeafType.STRING);
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public @Nullable String description() {
        return cursor.scalar("description", LeafType.STRING);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            final Paging paging,
            final GitHubAppIpAllowListEntriesFilter filter,
            final Function<GitHubIpAllowListEntrySelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "ipAllowListEntries",
                child -> selection.apply(new GitHubIpAllowListEntrySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of(
                        "orderBy", "IpAllowListEntryOrder", filter.orderBy(), GitHubIpAllowListEntryOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            final Paging paging, final Function<GitHubIpAllowListEntrySelector, R> selection) {
        return ipAllowListEntries(
                paging, GitHubAppIpAllowListEntriesFilterBuilder.builder().build(), selection);
    }

    @Override
    public String logoBackgroundColor() {
        return cursor.requiredScalar("logoBackgroundColor", LeafType.STRING);
    }

    @Override
    public String logoUrl(final GitHubAppLogoUrlFilter filter) {
        requireNonNull(filter, "filter");
        return cursor.requiredScalar("logoUrl", LeafType.STRING, Argument.of("size", "Int", filter.size()));
    }

    @Override
    public String logoUrl() {
        return logoUrl(GitHubAppLogoUrlFilterBuilder.builder().build());
    }

    @Override
    public String name() {
        return cursor.requiredScalar("name", LeafType.STRING);
    }

    @Override
    public String slug() {
        return cursor.requiredScalar("slug", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public String url() {
        return cursor.requiredScalar("url", LeafType.STRING);
    }
}
