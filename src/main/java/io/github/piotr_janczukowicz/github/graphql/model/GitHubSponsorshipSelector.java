package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSponsorshipSelector {

    Instant createdAt();

    String id();

    boolean isActive();

    boolean isOneTimePayment();

    @Nullable Boolean isSponsorOptedIntoEmail();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> R maintainer(Function<GitHubUserSelector, R> selection);

    @Nullable GitHubSponsorshipPaymentSource paymentSource();

    GitHubSponsorshipPrivacy privacyLevel();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> @Nullable R sponsor(Function<GitHubUserSelector, R> selection);

    <R extends @Nullable Object> @Nullable R sponsorEntity(Function<GitHubSponsorSelector, R> selection);

    <R extends @Nullable Object> R sponsorable(Function<GitHubSponsorableSelector, R> selection);

    <R extends @Nullable Object> @Nullable R tier(Function<GitHubSponsorsTierSelector, R> selection);

    @Nullable Instant tierSelectedAt();
}
