package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopyProjectV2InputBuilder {

    private String clientMutationId;
    private Boolean includeDraftIssues;
    private String ownerId;
    private String projectId;
    private String title;

    private GitHubCopyProjectV2InputBuilder() {}

    public static GitHubCopyProjectV2InputBuilder builder() {
        return new GitHubCopyProjectV2InputBuilder();
    }

    public static GitHubCopyProjectV2InputBuilder builder(final GitHubCopyProjectV2Input from) {
        return new GitHubCopyProjectV2InputBuilder()
                .clientMutationId(from.clientMutationId())
                .includeDraftIssues(from.includeDraftIssues())
                .ownerId(from.ownerId())
                .projectId(from.projectId())
                .title(from.title());
    }

    public GitHubCopyProjectV2InputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCopyProjectV2InputBuilder includeDraftIssues(final Boolean includeDraftIssues) {
        this.includeDraftIssues = includeDraftIssues;
        return this;
    }

    public GitHubCopyProjectV2InputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCopyProjectV2InputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubCopyProjectV2InputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCopyProjectV2Input build() {
        return new GitHubCopyProjectV2Input(clientMutationId, includeDraftIssues, ownerId, projectId, title);
    }
}
