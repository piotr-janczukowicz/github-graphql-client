package io.github.piotr_janczukowicz.github.graphql.model;

import java.time.Instant;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface SponsorshipSelector {

    Instant createdAt();

    String id();

    boolean isActive();

    boolean isOneTimePayment();

    @Nullable Boolean isSponsorOptedIntoEmail();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> R maintainer(Function<UserSelector, R> selection);

    @Nullable SponsorshipPaymentSource paymentSource();

    SponsorshipPrivacy privacyLevel();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R> @Nullable R sponsor(Function<UserSelector, R> selection);

    <R> @Nullable R sponsorEntity(Function<SponsorSelector, R> selection);

    <R> R sponsorable(Function<SponsorableSelector, R> selection);

    <R> @Nullable R tier(Function<SponsorsTierSelector, R> selection);

    @Nullable Instant tierSelectedAt();
}
