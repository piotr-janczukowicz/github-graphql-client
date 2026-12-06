package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCloneProjectInputBuilder {

    private String body;
    private String clientMutationId;
    private Boolean includeWorkflows;
    private String name;
    private Boolean isPublic;
    private String sourceId;
    private String targetOwnerId;

    private GitHubCloneProjectInputBuilder() {}

    public static GitHubCloneProjectInputBuilder builder() {
        return new GitHubCloneProjectInputBuilder();
    }

    public static GitHubCloneProjectInputBuilder builder(final GitHubCloneProjectInput from) {
        return new GitHubCloneProjectInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .includeWorkflows(from.includeWorkflows())
                .name(from.name())
                .isPublic(from.isPublic())
                .sourceId(from.sourceId())
                .targetOwnerId(from.targetOwnerId());
    }

    public GitHubCloneProjectInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCloneProjectInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCloneProjectInputBuilder includeWorkflows(final Boolean includeWorkflows) {
        this.includeWorkflows = includeWorkflows;
        return this;
    }

    public GitHubCloneProjectInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCloneProjectInputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubCloneProjectInputBuilder sourceId(final String sourceId) {
        this.sourceId = sourceId;
        return this;
    }

    public GitHubCloneProjectInputBuilder targetOwnerId(final String targetOwnerId) {
        this.targetOwnerId = targetOwnerId;
        return this;
    }

    public GitHubCloneProjectInput build() {
        return new GitHubCloneProjectInput(body, clientMutationId, includeWorkflows, name, isPublic, sourceId, targetOwnerId);
    }
}
