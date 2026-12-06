package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubTeamOrderField field;

    private GitHubTeamOrderBuilder() {}

    public static GitHubTeamOrderBuilder builder() {
        return new GitHubTeamOrderBuilder();
    }

    public static GitHubTeamOrderBuilder builder(final GitHubTeamOrder from) {
        return new GitHubTeamOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubTeamOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubTeamOrderBuilder field(final GitHubTeamOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubTeamOrder build() {
        return new GitHubTeamOrder(direction, field);
    }
}
