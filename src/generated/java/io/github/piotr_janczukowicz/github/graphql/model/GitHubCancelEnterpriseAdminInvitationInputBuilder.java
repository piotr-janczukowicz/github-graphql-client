package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCancelEnterpriseAdminInvitationInputBuilder {

    private String clientMutationId;
    private String invitationId;

    private GitHubCancelEnterpriseAdminInvitationInputBuilder() {}

    public static GitHubCancelEnterpriseAdminInvitationInputBuilder builder() {
        return new GitHubCancelEnterpriseAdminInvitationInputBuilder();
    }

    public static GitHubCancelEnterpriseAdminInvitationInputBuilder builder(final GitHubCancelEnterpriseAdminInvitationInput from) {
        return new GitHubCancelEnterpriseAdminInvitationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .invitationId(from.invitationId());
    }

    public GitHubCancelEnterpriseAdminInvitationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCancelEnterpriseAdminInvitationInputBuilder invitationId(final String invitationId) {
        this.invitationId = invitationId;
        return this;
    }

    public GitHubCancelEnterpriseAdminInvitationInput build() {
        return new GitHubCancelEnterpriseAdminInvitationInput(clientMutationId, invitationId);
    }
}
