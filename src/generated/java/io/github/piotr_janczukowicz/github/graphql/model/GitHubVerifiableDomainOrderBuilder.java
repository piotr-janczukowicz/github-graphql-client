package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubVerifiableDomainOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubVerifiableDomainOrderField field;

    private GitHubVerifiableDomainOrderBuilder() {}

    public static GitHubVerifiableDomainOrderBuilder builder() {
        return new GitHubVerifiableDomainOrderBuilder();
    }

    public static GitHubVerifiableDomainOrderBuilder builder(final GitHubVerifiableDomainOrder from) {
        return new GitHubVerifiableDomainOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubVerifiableDomainOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubVerifiableDomainOrderBuilder field(final GitHubVerifiableDomainOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubVerifiableDomainOrder build() {
        return new GitHubVerifiableDomainOrder(direction, field);
    }
}
