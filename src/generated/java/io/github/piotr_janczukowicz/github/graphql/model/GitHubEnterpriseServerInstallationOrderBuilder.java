package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseServerInstallationOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubEnterpriseServerInstallationOrderField field;

    private GitHubEnterpriseServerInstallationOrderBuilder() {}

    public static GitHubEnterpriseServerInstallationOrderBuilder builder() {
        return new GitHubEnterpriseServerInstallationOrderBuilder();
    }

    public static GitHubEnterpriseServerInstallationOrderBuilder builder(final GitHubEnterpriseServerInstallationOrder from) {
        return new GitHubEnterpriseServerInstallationOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubEnterpriseServerInstallationOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubEnterpriseServerInstallationOrderBuilder field(final GitHubEnterpriseServerInstallationOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubEnterpriseServerInstallationOrder build() {
        return new GitHubEnterpriseServerInstallationOrder(direction, field);
    }
}
