package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCommitDeploymentsFilterBuilder {

    private List<String> environments;
    private GitHubDeploymentOrder orderBy;

    private GitHubCommitDeploymentsFilterBuilder() {}

    public static GitHubCommitDeploymentsFilterBuilder builder() {
        return new GitHubCommitDeploymentsFilterBuilder();
    }

    public static GitHubCommitDeploymentsFilterBuilder builder(final GitHubCommitDeploymentsFilter from) {
        return new GitHubCommitDeploymentsFilterBuilder()
                .environments(from.environments())
                .orderBy(from.orderBy());
    }

    public GitHubCommitDeploymentsFilterBuilder environments(final List<String> environments) {
        this.environments = environments;
        return this;
    }

    public GitHubCommitDeploymentsFilterBuilder orderBy(final GitHubDeploymentOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubCommitDeploymentsFilter build() {
        return new GitHubCommitDeploymentsFilter(environments, orderBy);
    }
}
