package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAcceptEnterpriseAdministratorInvitationInputBuilder {

    private String clientMutationId;
    private String invitationId;

    private GitHubAcceptEnterpriseAdministratorInvitationInputBuilder() {}

    public static GitHubAcceptEnterpriseAdministratorInvitationInputBuilder builder() {
        return new GitHubAcceptEnterpriseAdministratorInvitationInputBuilder();
    }

    public static GitHubAcceptEnterpriseAdministratorInvitationInputBuilder builder(final GitHubAcceptEnterpriseAdministratorInvitationInput from) {
        return new GitHubAcceptEnterpriseAdministratorInvitationInputBuilder()
                .clientMutationId(from.clientMutationId())
                .invitationId(from.invitationId());
    }

    public GitHubAcceptEnterpriseAdministratorInvitationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAcceptEnterpriseAdministratorInvitationInputBuilder invitationId(final String invitationId) {
        this.invitationId = invitationId;
        return this;
    }

    public GitHubAcceptEnterpriseAdministratorInvitationInput build() {
        return new GitHubAcceptEnterpriseAdministratorInvitationInput(clientMutationId, invitationId);
    }
}
