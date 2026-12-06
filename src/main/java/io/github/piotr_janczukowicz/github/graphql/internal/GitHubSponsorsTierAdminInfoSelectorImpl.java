package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierAdminInfoSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierAdminInfoSponsorshipsFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorsTierAdminInfoSelectorImpl implements GitHubSponsorsTierAdminInfoSelector {

    private final Cursor cursor;

    GitHubSponsorsTierAdminInfoSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public boolean isDraft() {
        return cursor.requiredScalar("isDraft", LeafType.BOOLEAN);
    }

    @Override
    public boolean isPublished() {
        return cursor.requiredScalar("isPublished", LeafType.BOOLEAN);
    }

    @Override
    public boolean isRetired() {
        return cursor.requiredScalar("isRetired", LeafType.BOOLEAN);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorships(
            final Paging paging,
            final GitHubSponsorsTierAdminInfoSponsorshipsFilter filter,
            final Function<GitHubSponsorshipSelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "sponsorships",
                child -> selection.apply(new GitHubSponsorshipSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", "String", paging.cursor()),
                Argument.of("includePrivate", "Boolean", filter.includePrivate()),
                Argument.of("orderBy", "SponsorshipOrder", filter.orderBy(), GitHubSponsorshipOrder::toVariable));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> sponsorships(
            final Paging paging, final Function<GitHubSponsorshipSelector, R> selection) {
        return sponsorships(
                paging,
                GitHubSponsorsTierAdminInfoSponsorshipsFilterBuilder.builder().build(),
                selection);
    }
}
