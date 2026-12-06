package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubInviteEnterpriseMemberInputBuilder {

    private String clientMutationId;
    private String email;
    private String enterpriseId;
    private String invitee;

    private GitHubInviteEnterpriseMemberInputBuilder() {}

    public static GitHubInviteEnterpriseMemberInputBuilder builder() {
        return new GitHubInviteEnterpriseMemberInputBuilder();
    }

    public static GitHubInviteEnterpriseMemberInputBuilder builder(final GitHubInviteEnterpriseMemberInput from) {
        return new GitHubInviteEnterpriseMemberInputBuilder()
                .clientMutationId(from.clientMutationId())
                .email(from.email())
                .enterpriseId(from.enterpriseId())
                .invitee(from.invitee());
    }

    public GitHubInviteEnterpriseMemberInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubInviteEnterpriseMemberInputBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubInviteEnterpriseMemberInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubInviteEnterpriseMemberInputBuilder invitee(final String invitee) {
        this.invitee = invitee;
        return this;
    }

    public GitHubInviteEnterpriseMemberInput build() {
        return new GitHubInviteEnterpriseMemberInput(clientMutationId, email, enterpriseId, invitee);
    }
}
