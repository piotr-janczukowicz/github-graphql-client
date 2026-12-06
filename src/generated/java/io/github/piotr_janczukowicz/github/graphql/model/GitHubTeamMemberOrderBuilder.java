package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamMemberOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubTeamMemberOrderField field;

    private GitHubTeamMemberOrderBuilder() {}

    public static GitHubTeamMemberOrderBuilder builder() {
        return new GitHubTeamMemberOrderBuilder();
    }

    public static GitHubTeamMemberOrderBuilder builder(final GitHubTeamMemberOrder from) {
        return new GitHubTeamMemberOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubTeamMemberOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubTeamMemberOrderBuilder field(final GitHubTeamMemberOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubTeamMemberOrder build() {
        return new GitHubTeamMemberOrder(direction, field);
    }
}
