package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseOrderField field;

    private GitHubEnterpriseOrderBuilder() {}

    public static GitHubEnterpriseOrderBuilder builder() {
        return new GitHubEnterpriseOrderBuilder();
    }

    public static GitHubEnterpriseOrderBuilder builder(final GitHubEnterpriseOrder from) {
        return new GitHubEnterpriseOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseOrderBuilder field(final GitHubEnterpriseOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseOrder build() {
        return new GitHubEnterpriseOrder(direction, field);
    }
}
