package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateSponsorshipsInputBuilder {

    private String clientMutationId;
    private GitHubSponsorshipPrivacy privacyLevel;
    private Boolean receiveEmails;
    private Boolean recurring;
    private String sponsorLogin;
    private List<GitHubBulkSponsorship> sponsorships;

    private GitHubCreateSponsorshipsInputBuilder() {}

    public static GitHubCreateSponsorshipsInputBuilder builder() {
        return new GitHubCreateSponsorshipsInputBuilder();
    }

    public static GitHubCreateSponsorshipsInputBuilder builder(final GitHubCreateSponsorshipsInput from) {
        return new GitHubCreateSponsorshipsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .privacyLevel(from.privacyLevel())
                .receiveEmails(from.receiveEmails())
                .recurring(from.recurring())
                .sponsorLogin(from.sponsorLogin())
                .sponsorships(from.sponsorships());
    }

    public GitHubCreateSponsorshipsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateSponsorshipsInputBuilder privacyLevel(final GitHubSponsorshipPrivacy privacyLevel) {
        this.privacyLevel = privacyLevel;
        return this;
    }

    public GitHubCreateSponsorshipsInputBuilder receiveEmails(final Boolean receiveEmails) {
        this.receiveEmails = receiveEmails;
        return this;
    }

    public GitHubCreateSponsorshipsInputBuilder recurring(final Boolean recurring) {
        this.recurring = recurring;
        return this;
    }

    public GitHubCreateSponsorshipsInputBuilder sponsorLogin(final String sponsorLogin) {
        this.sponsorLogin = sponsorLogin;
        return this;
    }

    public GitHubCreateSponsorshipsInputBuilder sponsorships(final List<GitHubBulkSponsorship> sponsorships) {
        this.sponsorships = sponsorships;
        return this;
    }

    public GitHubCreateSponsorshipsInput build() {
        return new GitHubCreateSponsorshipsInput(clientMutationId, privacyLevel, receiveEmails, recurring, sponsorLogin, sponsorships);
    }
}
