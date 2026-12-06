package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseMemberInvitationOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseMemberInvitationOrderField field;

    private GitHubEnterpriseMemberInvitationOrderBuilder() {}

    public static GitHubEnterpriseMemberInvitationOrderBuilder builder() {
        return new GitHubEnterpriseMemberInvitationOrderBuilder();
    }

    public static GitHubEnterpriseMemberInvitationOrderBuilder builder(final GitHubEnterpriseMemberInvitationOrder from) {
        return new GitHubEnterpriseMemberInvitationOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseMemberInvitationOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseMemberInvitationOrderBuilder field(final GitHubEnterpriseMemberInvitationOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseMemberInvitationOrder build() {
        return new GitHubEnterpriseMemberInvitationOrder(direction, field);
    }
}
