package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubAppSelector {

    @Nullable String clientId();

    Instant createdAt();

    @Nullable Integer databaseId();

    @Nullable String description();

    String id();

    <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            Paging paging,
            GitHubAppIpAllowListEntriesFilter filter,
            Function<GitHubIpAllowListEntrySelector, R> selection);

    <R extends @Nullable Object> Connection<R> ipAllowListEntries(
            Paging paging, Function<GitHubIpAllowListEntrySelector, R> selection);

    String logoBackgroundColor();

    String logoUrl(GitHubAppLogoUrlFilter filter);

    String logoUrl();

    String name();

    String slug();

    Instant updatedAt();

    String url();
}
