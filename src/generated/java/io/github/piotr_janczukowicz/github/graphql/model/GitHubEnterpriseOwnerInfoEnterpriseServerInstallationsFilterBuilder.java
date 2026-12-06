package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder {

    private Boolean connectedOnly;
    private GitHubEnterpriseServerInstallationOrder orderBy;

    private GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder builder(final GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilter from) {
        return new GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder()
                .connectedOnly(from.connectedOnly())
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder connectedOnly(final Boolean connectedOnly) {
        this.connectedOnly = connectedOnly;
        return this;
    }

    public GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilterBuilder orderBy(final GitHubEnterpriseServerInstallationOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilter build() {
        return new GitHubEnterpriseOwnerInfoEnterpriseServerInstallationsFilter(connectedOnly, orderBy);
    }
}
