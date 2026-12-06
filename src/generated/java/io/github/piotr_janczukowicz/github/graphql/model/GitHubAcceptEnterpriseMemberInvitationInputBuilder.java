package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAcceptEnterpriseMemberInvitationInputBuilder {

    private String clientMutationId;
    private String invitationId;

    private GitHubAcceptEnterpriseMemberInvitationInputBuilder() {}

    public static GitHubAcceptEnterpriseMemberInvitationInputBuilder builder() {
        return new GitHubAcceptEnterpriseMemberInvitationInputBuilder();
    }

    public static GitHubAcceptEnterpriseMemberInvitationInputBuilder builder(final GitHubAcceptEnterpriseMemberInvitationInput from) {
        return new GitHubAcceptEnterpriseMemberInvitationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .invitationId(from.invitationId());
    }

    public GitHubAcceptEnterpriseMemberInvitationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAcceptEnterpriseMemberInvitationInputBuilder invitationId(final String invitationId) {
        this.invitationId = invitationId;
        return this;
    }

    public GitHubAcceptEnterpriseMemberInvitationInput build() {
        return new GitHubAcceptEnterpriseMemberInvitationInput(clientMutationId, invitationId);
    }
}
