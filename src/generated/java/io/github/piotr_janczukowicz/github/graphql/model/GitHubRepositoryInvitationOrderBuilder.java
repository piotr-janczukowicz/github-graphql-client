package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryInvitationOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubRepositoryInvitationOrderField field;

    private GitHubRepositoryInvitationOrderBuilder() {}

    public static GitHubRepositoryInvitationOrderBuilder builder() {
        return new GitHubRepositoryInvitationOrderBuilder();
    }

    public static GitHubRepositoryInvitationOrderBuilder builder(final GitHubRepositoryInvitationOrder from) {
        return new GitHubRepositoryInvitationOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubRepositoryInvitationOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubRepositoryInvitationOrderBuilder field(final GitHubRepositoryInvitationOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubRepositoryInvitationOrder build() {
        return new GitHubRepositoryInvitationOrder(direction, field);
    }
}
