package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAgentAssignmentInputBuilder {

    private String baseRef;
    private String customAgent;
    private String customInstructions;
    private String targetRepositoryId;

    private GitHubAgentAssignmentInputBuilder() {}

    public static GitHubAgentAssignmentInputBuilder builder() {
        return new GitHubAgentAssignmentInputBuilder();
    }

    public static GitHubAgentAssignmentInputBuilder builder(final GitHubAgentAssignmentInput from) {
        return new GitHubAgentAssignmentInputBuilder()
                .baseRef(from.baseRef())
                .customAgent(from.customAgent())
                .customInstructions(from.customInstructions())
                .targetRepositoryId(from.targetRepositoryId());
    }

    public GitHubAgentAssignmentInputBuilder baseRef(final String baseRef) {
        this.baseRef = baseRef;
        return this;
    }

    public GitHubAgentAssignmentInputBuilder customAgent(final String customAgent) {
        this.customAgent = customAgent;
        return this;
    }

    public GitHubAgentAssignmentInputBuilder customInstructions(final String customInstructions) {
        this.customInstructions = customInstructions;
        return this;
    }

    public GitHubAgentAssignmentInputBuilder targetRepositoryId(final String targetRepositoryId) {
        this.targetRepositoryId = targetRepositoryId;
        return this;
    }

    public GitHubAgentAssignmentInput build() {
        return new GitHubAgentAssignmentInput(baseRef, customAgent, customInstructions, targetRepositoryId);
    }
}
