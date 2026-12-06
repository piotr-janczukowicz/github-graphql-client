package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelEnterpriseMemberInvitationInputBuilder {

    private String clientMutationId;
    private String invitationId;

    private GitHubCancelEnterpriseMemberInvitationInputBuilder() {}

    public static GitHubCancelEnterpriseMemberInvitationInputBuilder builder() {
        return new GitHubCancelEnterpriseMemberInvitationInputBuilder();
    }

    public static GitHubCancelEnterpriseMemberInvitationInputBuilder builder(final GitHubCancelEnterpriseMemberInvitationInput from) {
        return new GitHubCancelEnterpriseMemberInvitationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .invitationId(from.invitationId());
    }

    public GitHubCancelEnterpriseMemberInvitationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCancelEnterpriseMemberInvitationInputBuilder invitationId(final String invitationId) {
        this.invitationId = invitationId;
        return this;
    }

    public GitHubCancelEnterpriseMemberInvitationInput build() {
        return new GitHubCancelEnterpriseMemberInvitationInput(clientMutationId, invitationId);
    }
}
