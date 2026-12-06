package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecurityAdvisoryOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSecurityAdvisoryOrderField field;

    private GitHubSecurityAdvisoryOrderBuilder() {}

    public static GitHubSecurityAdvisoryOrderBuilder builder() {
        return new GitHubSecurityAdvisoryOrderBuilder();
    }

    public static GitHubSecurityAdvisoryOrderBuilder builder(final GitHubSecurityAdvisoryOrder from) {
        return new GitHubSecurityAdvisoryOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSecurityAdvisoryOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSecurityAdvisoryOrderBuilder field(final GitHubSecurityAdvisoryOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSecurityAdvisoryOrder build() {
        return new GitHubSecurityAdvisoryOrder(direction, field);
    }
}
