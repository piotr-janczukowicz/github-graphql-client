package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryDeploymentsFilterBuilder {

    private List<String> environments;
    private GitHubDeploymentOrder orderBy;

    private GitHubRepositoryDeploymentsFilterBuilder() {}

    public static GitHubRepositoryDeploymentsFilterBuilder builder() {
        return new GitHubRepositoryDeploymentsFilterBuilder();
    }

    public static GitHubRepositoryDeploymentsFilterBuilder builder(final GitHubRepositoryDeploymentsFilter from) {
        return new GitHubRepositoryDeploymentsFilterBuilder()
                .environments(from.environments())
                .orderBy(from.orderBy());
    }

    public GitHubRepositoryDeploymentsFilterBuilder environments(final List<String> environments) {
        this.environments = environments;
        return this;
    }

    public GitHubRepositoryDeploymentsFilterBuilder orderBy(final GitHubDeploymentOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryDeploymentsFilter build() {
        return new GitHubRepositoryDeploymentsFilter(environments, orderBy);
    }
}
