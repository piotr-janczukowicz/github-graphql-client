package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateSponsorshipInputBuilder {

    private Integer amount;
    private String clientMutationId;
    private Boolean isRecurring;
    private GitHubSponsorshipPrivacy privacyLevel;
    private Boolean receiveEmails;
    private String sponsorId;
    private String sponsorLogin;
    private String sponsorableId;
    private String sponsorableLogin;
    private String tierId;

    private GitHubCreateSponsorshipInputBuilder() {}

    public static GitHubCreateSponsorshipInputBuilder builder() {
        return new GitHubCreateSponsorshipInputBuilder();
    }

    public static GitHubCreateSponsorshipInputBuilder builder(final GitHubCreateSponsorshipInput from) {
        return new GitHubCreateSponsorshipInputBuilder()
                .amount(from.amount())
                .clientMutationId(from.clientMutationId())
                .isRecurring(from.isRecurring())
                .privacyLevel(from.privacyLevel())
                .receiveEmails(from.receiveEmails())
                .sponsorId(from.sponsorId())
                .sponsorLogin(from.sponsorLogin())
                .sponsorableId(from.sponsorableId())
                .sponsorableLogin(from.sponsorableLogin())
                .tierId(from.tierId());
    }

    public GitHubCreateSponsorshipInputBuilder amount(final Integer amount) {
        this.amount = amount;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder isRecurring(final Boolean isRecurring) {
        this.isRecurring = isRecurring;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder privacyLevel(final GitHubSponsorshipPrivacy privacyLevel) {
        this.privacyLevel = privacyLevel;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder receiveEmails(final Boolean receiveEmails) {
        this.receiveEmails = receiveEmails;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder sponsorId(final String sponsorId) {
        this.sponsorId = sponsorId;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder sponsorLogin(final String sponsorLogin) {
        this.sponsorLogin = sponsorLogin;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder sponsorableId(final String sponsorableId) {
        this.sponsorableId = sponsorableId;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder sponsorableLogin(final String sponsorableLogin) {
        this.sponsorableLogin = sponsorableLogin;
        return this;
    }

    public GitHubCreateSponsorshipInputBuilder tierId(final String tierId) {
        this.tierId = tierId;
        return this;
    }

    public GitHubCreateSponsorshipInput build() {
        return new GitHubCreateSponsorshipInput(amount, clientMutationId, isRecurring, privacyLevel, receiveEmails, sponsorId, sponsorLogin, sponsorableId, sponsorableLogin, tierId);
    }
}
