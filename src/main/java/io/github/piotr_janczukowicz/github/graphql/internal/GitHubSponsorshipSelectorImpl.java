package io.github.piotr_janczukowicz.github.graphql.internal;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorableSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorsTierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPaymentSource;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipPrivacy;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSponsorshipSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubUserSelector;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSponsorshipSelectorImpl implements GitHubSponsorshipSelector {

    private final Cursor cursor;

    GitHubSponsorshipSelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public Instant createdAt() {
        return cursor.requiredScalar("createdAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public boolean isActive() {
        return cursor.requiredScalar("isActive", LeafType.BOOLEAN);
    }

    @Override
    public boolean isOneTimePayment() {
        return cursor.requiredScalar("isOneTimePayment", LeafType.BOOLEAN);
    }

    @Override
    public @Nullable Boolean isSponsorOptedIntoEmail() {
        return cursor.scalar("isSponsorOptedIntoEmail", LeafType.BOOLEAN);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> R maintainer(final Function<GitHubUserSelector, R> selection) {
        return cursor.requiredObject("maintainer", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public @Nullable GitHubSponsorshipPaymentSource paymentSource() {
        return cursor.scalar(
                "paymentSource",
                LeafType.ofEnum(GitHubSponsorshipPaymentSource::of, GitHubSponsorshipPaymentSource.GITHUB));
    }

    @Override
    public GitHubSponsorshipPrivacy privacyLevel() {
        return cursor.requiredScalar(
                "privacyLevel", LeafType.ofEnum(GitHubSponsorshipPrivacy::of, GitHubSponsorshipPrivacy.PRIVATE));
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> @Nullable R sponsor(final Function<GitHubUserSelector, R> selection) {
        return cursor.object("sponsor", child -> selection.apply(new GitHubUserSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R sponsorEntity(final Function<GitHubSponsorSelector, R> selection) {
        return cursor.object("sponsorEntity", child -> selection.apply(new GitHubSponsorSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R sponsorable(final Function<GitHubSponsorableSelector, R> selection) {
        return cursor.requiredObject("sponsorable", child -> selection.apply(new GitHubSponsorableSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> @Nullable R tier(final Function<GitHubSponsorsTierSelector, R> selection) {
        return cursor.object("tier", child -> selection.apply(new GitHubSponsorsTierSelectorImpl(child)));
    }

    @Override
    public @Nullable Instant tierSelectedAt() {
        return cursor.scalar("tierSelectedAt", LeafType.INSTANT);
    }
}
