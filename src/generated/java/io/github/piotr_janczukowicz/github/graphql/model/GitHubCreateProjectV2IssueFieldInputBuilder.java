package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateProjectV2IssueFieldInputBuilder {

    private String clientMutationId;
    private String issueFieldId;
    private String projectId;

    private GitHubCreateProjectV2IssueFieldInputBuilder() {}

    public static GitHubCreateProjectV2IssueFieldInputBuilder builder() {
        return new GitHubCreateProjectV2IssueFieldInputBuilder();
    }

    public static GitHubCreateProjectV2IssueFieldInputBuilder builder(final GitHubCreateProjectV2IssueFieldInput from) {
        return new GitHubCreateProjectV2IssueFieldInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueFieldId(from.issueFieldId())
                .projectId(from.projectId());
    }

    public GitHubCreateProjectV2IssueFieldInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateProjectV2IssueFieldInputBuilder issueFieldId(final String issueFieldId) {
        this.issueFieldId = issueFieldId;
        return this;
    }

    public GitHubCreateProjectV2IssueFieldInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubCreateProjectV2IssueFieldInput build() {
        return new GitHubCreateProjectV2IssueFieldInput(clientMutationId, issueFieldId, projectId);
    }
}
