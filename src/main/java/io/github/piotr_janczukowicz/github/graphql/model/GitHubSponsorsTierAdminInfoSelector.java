package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorsTierAdminInfoSelector {

    boolean isDraft();

    boolean isPublished();

    boolean isRetired();

    <R extends @Nullable Object> Connection<R> sponsorships(
            Paging paging,
            GitHubSponsorsTierAdminInfoSponsorshipsFilter filter,
            Function<GitHubSponsorshipSelector, R> selection);

    <R extends @Nullable Object> Connection<R> sponsorships(
            Paging paging, Function<GitHubSponsorshipSelector, R> selection);
}
