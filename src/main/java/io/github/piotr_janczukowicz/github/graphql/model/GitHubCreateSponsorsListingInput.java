package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Variables;
import java.util.Map;
import org.jspecify.annotations.Nullable;

public record GitHubCreateSponsorsListingInput(
        @Nullable GitHubSponsorsCountryOrRegionCode billingCountryOrRegionCode,
        @Nullable String clientMutationId,
        @Nullable String contactEmail,
        @Nullable String fiscalHostLogin,
        @Nullable String fiscallyHostedProjectProfileUrl,
        @Nullable String fullDescription,
        @Nullable GitHubSponsorsCountryOrRegionCode residenceCountryOrRegionCode,
        @Nullable String sponsorableLogin) {
    public Map<String, @Nullable Object> toVariable() {
        return Variables.builder()
                .value(
                        "billingCountryOrRegionCode",
                        billingCountryOrRegionCode,
                        GitHubSponsorsCountryOrRegionCode::value)
                .value("clientMutationId", clientMutationId)
                .value("contactEmail", contactEmail)
                .value("fiscalHostLogin", fiscalHostLogin)
                .value("fiscallyHostedProjectProfileUrl", fiscallyHostedProjectProfileUrl)
                .value("fullDescription", fullDescription)
                .value(
                        "residenceCountryOrRegionCode",
                        residenceCountryOrRegionCode,
                        GitHubSponsorsCountryOrRegionCode::value)
                .value("sponsorableLogin", sponsorableLogin)
                .build();
    }
}
