package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubUpdateSponsorshipPreferencesInput(
        @Nullable String clientMutationId,
        @Nullable GitHubSponsorshipPrivacy privacyLevel,
        @Nullable Boolean receiveEmails,
        @Nullable String sponsorId,
        @Nullable String sponsorLogin,
        @Nullable String sponsorableId,
        @Nullable String sponsorableLogin) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("privacyLevel", privacyLevel, GitHubSponsorshipPrivacy::value)
                .value("receiveEmails", receiveEmails)
                .value("sponsorId", sponsorId)
                .value("sponsorLogin", sponsorLogin)
                .value("sponsorableId", sponsorableId)
                .value("sponsorableLogin", sponsorableLogin)
                .build();
    }
}
