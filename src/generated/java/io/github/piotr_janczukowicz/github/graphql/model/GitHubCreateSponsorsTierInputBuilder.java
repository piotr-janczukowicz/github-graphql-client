package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateSponsorsTierInputBuilder {

    private Integer amount;
    private String clientMutationId;
    private String description;
    private Boolean isRecurring;
    private Boolean publish;
    private String repositoryId;
    private String repositoryName;
    private String repositoryOwnerLogin;
    private String sponsorableId;
    private String sponsorableLogin;
    private String welcomeMessage;

    private GitHubCreateSponsorsTierInputBuilder() {}

    public static GitHubCreateSponsorsTierInputBuilder builder() {
        return new GitHubCreateSponsorsTierInputBuilder();
    }

    public static GitHubCreateSponsorsTierInputBuilder builder(final GitHubCreateSponsorsTierInput from) {
        return new GitHubCreateSponsorsTierInputBuilder()
                .amount(from.amount())
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .isRecurring(from.isRecurring())
                .publish(from.publish())
                .repositoryId(from.repositoryId())
                .repositoryName(from.repositoryName())
                .repositoryOwnerLogin(from.repositoryOwnerLogin())
                .sponsorableId(from.sponsorableId())
                .sponsorableLogin(from.sponsorableLogin())
                .welcomeMessage(from.welcomeMessage());
    }

    public GitHubCreateSponsorsTierInputBuilder amount(final Integer amount) {
        this.amount = amount;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder isRecurring(final Boolean isRecurring) {
        this.isRecurring = isRecurring;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder publish(final Boolean publish) {
        this.publish = publish;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder repositoryOwnerLogin(final String repositoryOwnerLogin) {
        this.repositoryOwnerLogin = repositoryOwnerLogin;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder sponsorableId(final String sponsorableId) {
        this.sponsorableId = sponsorableId;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder sponsorableLogin(final String sponsorableLogin) {
        this.sponsorableLogin = sponsorableLogin;
        return this;
    }

    public GitHubCreateSponsorsTierInputBuilder welcomeMessage(final String welcomeMessage) {
        this.welcomeMessage = welcomeMessage;
        return this;
    }

    public GitHubCreateSponsorsTierInput build() {
        return new GitHubCreateSponsorsTierInput(amount, clientMutationId, description, isRecurring, publish, repositoryId, repositoryName, repositoryOwnerLogin, sponsorableId, sponsorableLogin, welcomeMessage);
    }
}
