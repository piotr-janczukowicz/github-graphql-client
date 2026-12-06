package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateSponsorshipPreferencesInputBuilder {

    private String clientMutationId;
    private GitHubSponsorshipPrivacy privacyLevel;
    private Boolean receiveEmails;
    private String sponsorId;
    private String sponsorLogin;
    private String sponsorableId;
    private String sponsorableLogin;

    private GitHubUpdateSponsorshipPreferencesInputBuilder() {}

    public static GitHubUpdateSponsorshipPreferencesInputBuilder builder() {
        return new GitHubUpdateSponsorshipPreferencesInputBuilder();
    }

    public static GitHubUpdateSponsorshipPreferencesInputBuilder builder(final GitHubUpdateSponsorshipPreferencesInput from) {
        return new GitHubUpdateSponsorshipPreferencesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .privacyLevel(from.privacyLevel())
                .receiveEmails(from.receiveEmails())
                .sponsorId(from.sponsorId())
                .sponsorLogin(from.sponsorLogin())
                .sponsorableId(from.sponsorableId())
                .sponsorableLogin(from.sponsorableLogin());
    }

    public GitHubUpdateSponsorshipPreferencesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateSponsorshipPreferencesInputBuilder privacyLevel(final GitHubSponsorshipPrivacy privacyLevel) {
        this.privacyLevel = privacyLevel;
        return this;
    }

    public GitHubUpdateSponsorshipPreferencesInputBuilder receiveEmails(final Boolean receiveEmails) {
        this.receiveEmails = receiveEmails;
        return this;
    }

    public GitHubUpdateSponsorshipPreferencesInputBuilder sponsorId(final String sponsorId) {
        this.sponsorId = sponsorId;
        return this;
    }

    public GitHubUpdateSponsorshipPreferencesInputBuilder sponsorLogin(final String sponsorLogin) {
        this.sponsorLogin = sponsorLogin;
        return this;
    }

    public GitHubUpdateSponsorshipPreferencesInputBuilder sponsorableId(final String sponsorableId) {
        this.sponsorableId = sponsorableId;
        return this;
    }

    public GitHubUpdateSponsorshipPreferencesInputBuilder sponsorableLogin(final String sponsorableLogin) {
        this.sponsorableLogin = sponsorableLogin;
        return this;
    }

    public GitHubUpdateSponsorshipPreferencesInput build() {
        return new GitHubUpdateSponsorshipPreferencesInput(clientMutationId, privacyLevel, receiveEmails, sponsorId, sponsorLogin, sponsorableId, sponsorableLogin);
    }
}
