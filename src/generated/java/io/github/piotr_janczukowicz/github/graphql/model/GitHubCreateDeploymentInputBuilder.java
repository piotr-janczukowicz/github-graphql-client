package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateDeploymentInputBuilder {

    private Boolean autoMerge;
    private String clientMutationId;
    private String description;
    private String environment;
    private String payload;
    private String refId;
    private String repositoryId;
    private List<String> requiredContexts;
    private String task;

    private GitHubCreateDeploymentInputBuilder() {}

    public static GitHubCreateDeploymentInputBuilder builder() {
        return new GitHubCreateDeploymentInputBuilder();
    }

    public static GitHubCreateDeploymentInputBuilder builder(final GitHubCreateDeploymentInput from) {
        return new GitHubCreateDeploymentInputBuilder()
                .autoMerge(from.autoMerge())
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .environment(from.environment())
                .payload(from.payload())
                .refId(from.refId())
                .repositoryId(from.repositoryId())
                .requiredContexts(from.requiredContexts())
                .task(from.task());
    }

    public GitHubCreateDeploymentInputBuilder autoMerge(final Boolean autoMerge) {
        this.autoMerge = autoMerge;
        return this;
    }

    public GitHubCreateDeploymentInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateDeploymentInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateDeploymentInputBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitHubCreateDeploymentInputBuilder payload(final String payload) {
        this.payload = payload;
        return this;
    }

    public GitHubCreateDeploymentInputBuilder refId(final String refId) {
        this.refId = refId;
        return this;
    }

    public GitHubCreateDeploymentInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateDeploymentInputBuilder requiredContexts(final List<String> requiredContexts) {
        this.requiredContexts = requiredContexts;
        return this;
    }

    public GitHubCreateDeploymentInputBuilder task(final String task) {
        this.task = task;
        return this;
    }

    public GitHubCreateDeploymentInput build() {
        return new GitHubCreateDeploymentInput(autoMerge, clientMutationId, description, environment, payload, refId, repositoryId, requiredContexts, task);
    }
}
