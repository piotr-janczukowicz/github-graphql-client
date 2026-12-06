package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseAdministratorInvitationOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseAdministratorInvitationOrderField field;

    private GitHubEnterpriseAdministratorInvitationOrderBuilder() {}

    public static GitHubEnterpriseAdministratorInvitationOrderBuilder builder() {
        return new GitHubEnterpriseAdministratorInvitationOrderBuilder();
    }

    public static GitHubEnterpriseAdministratorInvitationOrderBuilder builder(final GitHubEnterpriseAdministratorInvitationOrder from) {
        return new GitHubEnterpriseAdministratorInvitationOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseAdministratorInvitationOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseAdministratorInvitationOrderBuilder field(final GitHubEnterpriseAdministratorInvitationOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseAdministratorInvitationOrder build() {
        return new GitHubEnterpriseAdministratorInvitationOrder(direction, field);
    }
}
