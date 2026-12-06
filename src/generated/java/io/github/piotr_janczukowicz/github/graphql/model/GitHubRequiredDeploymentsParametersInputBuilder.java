package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRequiredDeploymentsParametersInputBuilder {

    private List<String> requiredDeploymentEnvironments;

    private GitHubRequiredDeploymentsParametersInputBuilder() {}

    public static GitHubRequiredDeploymentsParametersInputBuilder builder() {
        return new GitHubRequiredDeploymentsParametersInputBuilder();
    }

    public static GitHubRequiredDeploymentsParametersInputBuilder builder(final GitHubRequiredDeploymentsParametersInput from) {
        return new GitHubRequiredDeploymentsParametersInputBuilder()
                .requiredDeploymentEnvironments(from.requiredDeploymentEnvironments());
    }

    public GitHubRequiredDeploymentsParametersInputBuilder requiredDeploymentEnvironments(final List<String> requiredDeploymentEnvironments) {
        this.requiredDeploymentEnvironments = requiredDeploymentEnvironments;
        return this;
    }

    public GitHubRequiredDeploymentsParametersInput build() {
        return new GitHubRequiredDeploymentsParametersInput(requiredDeploymentEnvironments);
    }
}
