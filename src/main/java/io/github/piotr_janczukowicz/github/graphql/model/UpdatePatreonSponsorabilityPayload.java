package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record UpdatePatreonSponsorabilityPayload(
        @Nullable String clientMutationId,
        Boolean enablePatreonSponsorships,
        @Nullable String sponsorableLogin) {
    public UpdatePatreonSponsorabilityPayload {
        requireNonNull(enablePatreonSponsorships, "enablePatreonSponsorships");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("enablePatreonSponsorships", enablePatreonSponsorships)
                .value("sponsorableLogin", sponsorableLogin)
                .build();
    }
}
