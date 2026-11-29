package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateSponsorshipPayload(
        @Nullable Integer amount,
        @Nullable String clientMutationId,
        @Nullable Boolean isRecurring,
        @Nullable SponsorshipPrivacy privacyLevel,
        @Nullable Boolean receiveEmails,
        @Nullable String sponsorId,
        @Nullable String sponsorLogin,
        @Nullable String sponsorableId,
        @Nullable String sponsorableLogin,
        @Nullable String tierId) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("amount", amount)
                .value("clientMutationId", clientMutationId)
                .value("isRecurring", isRecurring)
                .value("privacyLevel", privacyLevel, SponsorshipPrivacy::value)
                .value("receiveEmails", receiveEmails)
                .value("sponsorId", sponsorId)
                .value("sponsorLogin", sponsorLogin)
                .value("sponsorableId", sponsorableId)
                .value("sponsorableLogin", sponsorableLogin)
                .value("tierId", tierId)
                .build();
    }
}
