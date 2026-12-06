package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCloneTemplateRepositoryInputBuilder {

    private String clientMutationId;
    private String description;
    private Boolean includeAllBranches;
    private String name;
    private String ownerId;
    private String repositoryId;
    private GitHubRepositoryVisibility visibility;

    private GitHubCloneTemplateRepositoryInputBuilder() {}

    public static GitHubCloneTemplateRepositoryInputBuilder builder() {
        return new GitHubCloneTemplateRepositoryInputBuilder();
    }

    public static GitHubCloneTemplateRepositoryInputBuilder builder(final GitHubCloneTemplateRepositoryInput from) {
        return new GitHubCloneTemplateRepositoryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .description(from.description())
                .includeAllBranches(from.includeAllBranches())
                .name(from.name())
                .ownerId(from.ownerId())
                .repositoryId(from.repositoryId())
                .visibility(from.visibility());
    }

    public GitHubCloneTemplateRepositoryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCloneTemplateRepositoryInputBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCloneTemplateRepositoryInputBuilder includeAllBranches(final Boolean includeAllBranches) {
        this.includeAllBranches = includeAllBranches;
        return this;
    }

    public GitHubCloneTemplateRepositoryInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCloneTemplateRepositoryInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCloneTemplateRepositoryInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCloneTemplateRepositoryInputBuilder visibility(final GitHubRepositoryVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCloneTemplateRepositoryInput build() {
        return new GitHubCloneTemplateRepositoryInput(clientMutationId, description, includeAllBranches, name, ownerId, repositoryId, visibility);
    }
}
