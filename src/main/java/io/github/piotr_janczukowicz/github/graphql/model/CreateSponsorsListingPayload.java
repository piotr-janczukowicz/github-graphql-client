package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record CreateSponsorsListingPayload(
        @Nullable SponsorsCountryOrRegionCode billingCountryOrRegionCode,
        @Nullable String clientMutationId,
        @Nullable String contactEmail,
        @Nullable String fiscalHostLogin,
        @Nullable String fiscallyHostedProjectProfileUrl,
        @Nullable String fullDescription,
        @Nullable SponsorsCountryOrRegionCode residenceCountryOrRegionCode,
        @Nullable String sponsorableLogin) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value("billingCountryOrRegionCode", billingCountryOrRegionCode, SponsorsCountryOrRegionCode::value)
                .value("clientMutationId", clientMutationId)
                .value("contactEmail", contactEmail)
                .value("fiscalHostLogin", fiscalHostLogin)
                .value("fiscallyHostedProjectProfileUrl", fiscallyHostedProjectProfileUrl)
                .value("fullDescription", fullDescription)
                .value("residenceCountryOrRegionCode", residenceCountryOrRegionCode, SponsorsCountryOrRegionCode::value)
                .value("sponsorableLogin", sponsorableLogin)
                .build();
    }
}
