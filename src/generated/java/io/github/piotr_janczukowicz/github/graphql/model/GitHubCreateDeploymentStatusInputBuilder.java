package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateDeploymentStatusInputBuilder {

    private Boolean autoInactive;
    private String clientMutationId;
    private String deploymentId;
    private String description;
    private String environment;
    private String environmentUrl;
    private String logUrl;
    private GitHubDeploymentStatusState state;

    private GitHubCreateDeploymentStatusInputBuilder() {}

    public static GitHubCreateDeploymentStatusInputBuilder builder() {
        return new GitHubCreateDeploymentStatusInputBuilder();
    }

    public static GitHubCreateDeploymentStatusInputBuilder builder(final GitHubCreateDeploymentStatusInput from) {
        return new GitHubCreateDeploymentStatusInputBuilder()
                .autoInactive(from.autoInactive())
                .clientMutationId(from.clientMutationId())
                .deploymentId(from.deploymentId())
                .description(from.description())
                .environment(from.environment())
                .environmentUrl(from.environmentUrl())
                .logUrl(from.logUrl())
                .state(from.state());
    }

    public GitHubCreateDeploymentStatusInputBuilder autoInactive(final Boolean autoInactive) {
        this.autoInactive = autoInactive;
        return this;
    }

    public GitHubCreateDeploymentStatusInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateDeploymentStatusInputBuilder deploymentId(final String deploymentId) {
        this.deploymentId = deploymentId;
        return this;
    }

    public GitHubCreateDeploymentStatusInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateDeploymentStatusInputBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCreateDeploymentStatusInputBuilder environmentUrl(final String environmentUrl) {
        this.environmentUrl = environmentUrl;
        return this;
    }

    public GitHubCreateDeploymentStatusInputBuilder logUrl(final String logUrl) {
        this.logUrl = logUrl;
        return this;
    }

    public GitHubCreateDeploymentStatusInputBuilder state(final GitHubDeploymentStatusState state) {
        this.state = state;
        return this;
    }

    public GitHubCreateDeploymentStatusInput build() {
        return new GitHubCreateDeploymentStatusInput(autoInactive, clientMutationId, deploymentId, description, environment, environmentUrl, logUrl, state);
    }
}
