package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseServerUserAccountEmailOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseServerUserAccountEmailOrderField field;

    private GitHubEnterpriseServerUserAccountEmailOrderBuilder() {}

    public static GitHubEnterpriseServerUserAccountEmailOrderBuilder builder() {
        return new GitHubEnterpriseServerUserAccountEmailOrderBuilder();
    }

    public static GitHubEnterpriseServerUserAccountEmailOrderBuilder builder(final GitHubEnterpriseServerUserAccountEmailOrder from) {
        return new GitHubEnterpriseServerUserAccountEmailOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseServerUserAccountEmailOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseServerUserAccountEmailOrderBuilder field(final GitHubEnterpriseServerUserAccountEmailOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseServerUserAccountEmailOrder build() {
        return new GitHubEnterpriseServerUserAccountEmailOrder(direction, field);
    }
}
