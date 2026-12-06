package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateAttributionInvitationInputBuilder {

    private String clientMutationId;
    private String ownerId;
    private String sourceId;
    private String targetId;

    private GitHubCreateAttributionInvitationInputBuilder() {}

    public static GitHubCreateAttributionInvitationInputBuilder builder() {
        return new GitHubCreateAttributionInvitationInputBuilder();
    }

    public static GitHubCreateAttributionInvitationInputBuilder builder(final GitHubCreateAttributionInvitationInput from) {
        return new GitHubCreateAttributionInvitationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ownerId(from.ownerId())
                .sourceId(from.sourceId())
                .targetId(from.targetId());
    }

    public GitHubCreateAttributionInvitationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateAttributionInvitationInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCreateAttributionInvitationInputBuilder sourceId(final String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public GitHubCreateAttributionInvitationInputBuilder targetId(final String targetId) {
        this.targetId = targetId;
        return this;
    }

    public GitHubCreateAttributionInvitationInput build() {
        return new GitHubCreateAttributionInvitationInput(clientMutationId, ownerId, sourceId, targetId);
    }
}
