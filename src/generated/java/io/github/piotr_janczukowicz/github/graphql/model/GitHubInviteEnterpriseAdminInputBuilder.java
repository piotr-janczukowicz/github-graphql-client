package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubInviteEnterpriseAdminInputBuilder {

    private String clientMutationId;
    private String email;
    private String enterpriseId;
    private String invitee;
    private GitHubEnterpriseAdministratorRole role;

    private GitHubInviteEnterpriseAdminInputBuilder() {}

    public static GitHubInviteEnterpriseAdminInputBuilder builder() {
        return new GitHubInviteEnterpriseAdminInputBuilder();
    }

    public static GitHubInviteEnterpriseAdminInputBuilder builder(final GitHubInviteEnterpriseAdminInput from) {
        return new GitHubInviteEnterpriseAdminInputBuilder()
                .clientMutationId(from.clientMutationId())
                .email(from.email())
                .enterpriseId(from.enterpriseId())
                .invitee(from.invitee())
                .role(from.role());
    }

    public GitHubInviteEnterpriseAdminInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubInviteEnterpriseAdminInputBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubInviteEnterpriseAdminInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubInviteEnterpriseAdminInputBuilder invitee(final String invitee) {
        this.invitee = invitee;
        return this;
    }

    public GitHubInviteEnterpriseAdminInputBuilder role(final GitHubEnterpriseAdministratorRole role) {
        this.role = role;
        return this;
    }

    public GitHubInviteEnterpriseAdminInput build() {
        return new GitHubInviteEnterpriseAdminInput(clientMutationId, email, enterpriseId, invitee, role);
    }
}
