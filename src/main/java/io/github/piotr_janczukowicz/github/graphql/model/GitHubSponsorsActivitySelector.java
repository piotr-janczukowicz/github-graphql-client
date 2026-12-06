package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorsActivitySelector {

    GitHubSponsorsActivityAction action();

    @Nullable GitHubSponsorshipPrivacy currentPrivacyLevel();

    String id();

    @Nullable GitHubSponsorshipPaymentSource paymentSource();

    <R extends @Nullable Object> @Nullable R previousSponsorsTier(Function<GitHubSponsorsTierSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsor(Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> R sponsorable(Function<GitHubSponsorableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorsTier(Function<GitHubSponsorsTierSelector, R> selection);

    @Nullable Instant timestamp();

    boolean viaBulkSponsorship();
}
