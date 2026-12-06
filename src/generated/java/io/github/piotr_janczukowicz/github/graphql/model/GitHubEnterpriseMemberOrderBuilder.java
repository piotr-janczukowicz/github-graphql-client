package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseMemberOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseMemberOrderField field;

    private GitHubEnterpriseMemberOrderBuilder() {}

    public static GitHubEnterpriseMemberOrderBuilder builder() {
        return new GitHubEnterpriseMemberOrderBuilder();
    }

    public static GitHubEnterpriseMemberOrderBuilder builder(final GitHubEnterpriseMemberOrder from) {
        return new GitHubEnterpriseMemberOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseMemberOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseMemberOrderBuilder field(final GitHubEnterpriseMemberOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseMemberOrder build() {
        return new GitHubEnterpriseMemberOrder(direction, field);
    }
}
