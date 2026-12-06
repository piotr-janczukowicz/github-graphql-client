package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateSponsorshipInput(
        @Nullable Integer amount,
        @Nullable String clientMutationId,
        @Nullable Boolean isRecurring,
        @Nullable GitHubSponsorshipPrivacy privacyLevel,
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
                .value("privacyLevel", privacyLevel, GitHubSponsorshipPrivacy::value)
                .value("receiveEmails", receiveEmails)
                .value("sponsorId", sponsorId)
                .value("sponsorLogin", sponsorLogin)
                .value("sponsorableId", sponsorableId)
                .value("sponsorableLogin", sponsorableLogin)
                .value("tierId", tierId)
                .build();
    }
}
