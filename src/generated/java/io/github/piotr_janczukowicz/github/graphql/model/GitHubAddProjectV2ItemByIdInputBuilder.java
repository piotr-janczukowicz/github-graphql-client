package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddProjectV2ItemByIdInputBuilder {

    private String clientMutationId;
    private String contentId;
    private String projectId;

    private GitHubAddProjectV2ItemByIdInputBuilder() {}

    public static GitHubAddProjectV2ItemByIdInputBuilder builder() {
        return new GitHubAddProjectV2ItemByIdInputBuilder();
    }

    public static GitHubAddProjectV2ItemByIdInputBuilder builder(final GitHubAddProjectV2ItemByIdInput from) {
        return new GitHubAddProjectV2ItemByIdInputBuilder()
                .clientMutationId(from.clientMutationId())
                .contentId(from.contentId())
                .projectId(from.projectId());
    }

    public GitHubAddProjectV2ItemByIdInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddProjectV2ItemByIdInputBuilder contentId(final String contentId) {
        this.contentId = contentId;
        return this;
    }

    public GitHubAddProjectV2ItemByIdInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubAddProjectV2ItemByIdInput build() {
        return new GitHubAddProjectV2ItemByIdInput(clientMutationId, contentId, projectId);
    }
}
