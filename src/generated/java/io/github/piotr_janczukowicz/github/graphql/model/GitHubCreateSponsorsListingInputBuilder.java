package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateSponsorsListingInputBuilder {

    private GitHubSponsorsCountryOrRegionCode billingCountryOrRegionCode;
    private String clientMutationId;
    private String contactEmail;
    private String fiscalHostLogin;
    private String fiscallyHostedProjectProfileUrl;
    private String fullDescription;
    private GitHubSponsorsCountryOrRegionCode residenceCountryOrRegionCode;
    private String sponsorableLogin;

    private GitHubCreateSponsorsListingInputBuilder() {}

    public static GitHubCreateSponsorsListingInputBuilder builder() {
        return new GitHubCreateSponsorsListingInputBuilder();
    }

    public static GitHubCreateSponsorsListingInputBuilder builder(final GitHubCreateSponsorsListingInput from) {
        return new GitHubCreateSponsorsListingInputBuilder()
                .billingCountryOrRegionCode(from.billingCountryOrRegionCode())
                .clientMutationId(from.clientMutationId())
                .contactEmail(from.contactEmail())
                .fiscalHostLogin(from.fiscalHostLogin())
                .fiscallyHostedProjectProfileUrl(from.fiscallyHostedProjectProfileUrl())
                .fullDescription(from.fullDescription())
                .residenceCountryOrRegionCode(from.residenceCountryOrRegionCode())
                .sponsorableLogin(from.sponsorableLogin());
    }

    public GitHubCreateSponsorsListingInputBuilder billingCountryOrRegionCode(final GitHubSponsorsCountryOrRegionCode billingCountryOrRegionCode) {
        this.billingCountryOrRegionCode = billingCountryOrRegionCode;
        return this;
    }

    public GitHubCreateSponsorsListingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateSponsorsListingInputBuilder contactEmail(final String contactEmail) {
        this.contactEmail = contactEmail;
        return this;
    }

    public GitHubCreateSponsorsListingInputBuilder fiscalHostLogin(final String fiscalHostLogin) {
        this.fiscalHostLogin = fiscalHostLogin;
        return this;
    }

    public GitHubCreateSponsorsListingInputBuilder fiscallyHostedProjectProfileUrl(final String fiscallyHostedProjectProfileUrl) {
        this.fiscallyHostedProjectProfileUrl = fiscallyHostedProjectProfileUrl;
        return this;
    }

    public GitHubCreateSponsorsListingInputBuilder fullDescription(final String fullDescription) {
        this.fullDescription = fullDescription;
        return this;
    }

    public GitHubCreateSponsorsListingInputBuilder residenceCountryOrRegionCode(final GitHubSponsorsCountryOrRegionCode residenceCountryOrRegionCode) {
        this.residenceCountryOrRegionCode = residenceCountryOrRegionCode;
        return this;
    }

    public GitHubCreateSponsorsListingInputBuilder sponsorableLogin(final String sponsorableLogin) {
        this.sponsorableLogin = sponsorableLogin;
        return this;
    }

    public GitHubCreateSponsorsListingInput build() {
        return new GitHubCreateSponsorsListingInput(billingCountryOrRegionCode, clientMutationId, contactEmail, fiscalHostLogin, fiscallyHostedProjectProfileUrl, fullDescription, residenceCountryOrRegionCode, sponsorableLogin);
    }
}
