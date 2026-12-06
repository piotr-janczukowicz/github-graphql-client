package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivityAction;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsActivitySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPaymentSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPrivacy;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorsActivitySelectorImpl implements GitHubSponsorsActivitySelector {

    private final Cursor cursor;

    GitHubSponsorsActivitySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubSponsorsActivityAction action() {
        return cursor.requiredScalar(
                "action",
                LeafType.ofEnum(GitHubSponsorsActivityAction::of, GitHubSponsorsActivityAction.CANCELLED_SPONSORSHIP));
    }

    @Override
    public @Nullable GitHubSponsorshipPrivacy currentPrivacyLevel() {
        return cursor.scalar(
                "currentPrivacyLevel", LeafType.ofEnum(GitHubSponsorshipPrivacy::of, GitHubSponsorshipPrivacy.PRIVATE));
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public @Nullable GitHubSponsorshipPaymentSource paymentSource() {
        return cursor.scalar(
                "paymentSource",
                LeafType.ofEnum(GitHubSponsorshipPaymentSource::of, GitHubSponsorshipPaymentSource.GITHUB));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R previousSponsorsTier(
            final Function<GitHubSponsorsTierSelector, R> selection) {
        return cursor.object(
                "previousSponsorsTier", child -> selection.apply(new GitHubSponsorsTierSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsor(final Function<GitHubSponsorSelector, R> selection) {
        return cursor.object("sponsor", child -> selection.apply(new GitHubSponsorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R sponsorable(final Function<GitHubSponsorableSelector, R> selection) {
        return cursor.requiredObject("sponsorable", child -> selection.apply(new GitHubSponsorableSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorsTier(
            final Function<GitHubSponsorsTierSelector, R> selection) {
        return cursor.object("sponsorsTier", child -> selection.apply(new GitHubSponsorsTierSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant timestamp() {
        return cursor.scalar("timestamp", LeafType.INSTANT);
    }

    @Override
    public boolean viaBulkSponsorship() {
        return cursor.requiredScalar("viaBulkSponsorship", LeafType.BOOLEAN);
    }
}
