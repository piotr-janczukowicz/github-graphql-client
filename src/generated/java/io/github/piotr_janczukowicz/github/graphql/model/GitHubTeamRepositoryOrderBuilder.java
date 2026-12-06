package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamRepositoryOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubTeamRepositoryOrderField field;

    private GitHubTeamRepositoryOrderBuilder() {}

    public static GitHubTeamRepositoryOrderBuilder builder() {
        return new GitHubTeamRepositoryOrderBuilder();
    }

    public static GitHubTeamRepositoryOrderBuilder builder(final GitHubTeamRepositoryOrder from) {
        return new GitHubTeamRepositoryOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubTeamRepositoryOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubTeamRepositoryOrderBuilder field(final GitHubTeamRepositoryOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubTeamRepositoryOrder build() {
        return new GitHubTeamRepositoryOrder(direction, field);
    }
}
