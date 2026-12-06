package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseServerUserAccountOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseServerUserAccountOrderField field;

    private GitHubEnterpriseServerUserAccountOrderBuilder() {}

    public static GitHubEnterpriseServerUserAccountOrderBuilder builder() {
        return new GitHubEnterpriseServerUserAccountOrderBuilder();
    }

    public static GitHubEnterpriseServerUserAccountOrderBuilder builder(final GitHubEnterpriseServerUserAccountOrder from) {
        return new GitHubEnterpriseServerUserAccountOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseServerUserAccountOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseServerUserAccountOrderBuilder field(final GitHubEnterpriseServerUserAccountOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseServerUserAccountOrder build() {
        return new GitHubEnterpriseServerUserAccountOrder(direction, field);
    }
}
