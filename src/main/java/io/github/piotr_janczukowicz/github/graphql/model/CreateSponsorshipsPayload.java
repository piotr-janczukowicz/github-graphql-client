package io.github.piotr_janczukowicz.github.graphql.model;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateSponsorshipsPayload(
        @Nullable String clientMutationId,
        @Nullable SponsorshipPrivacy privacyLevel,
        @Nullable Boolean receiveEmails,
        @Nullable Boolean recurring,
        String sponsorLogin,
        List<BulkSponsorship> sponsorships) {
    public CreateSponsorshipsPayload {
        requireNonNull(sponsorLogin, "sponsorLogin");
        sponsorships = ListUtils.copyOf(sponsorships, "sponsorships");
    }

    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("clientMutationId", clientMutationId)
                .value("privacyLevel", privacyLevel, SponsorshipPrivacy::value)
                .value("receiveEmails", receiveEmails)
                .value("recurring", recurring)
                .value("sponsorLogin", sponsorLogin)
                .values("sponsorships", sponsorships, BulkSponsorship::toVariable)
                .build();
    }
}
