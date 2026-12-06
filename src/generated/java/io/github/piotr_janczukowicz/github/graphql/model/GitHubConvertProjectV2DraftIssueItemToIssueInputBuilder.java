package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder {

    private String clientMutationId;
    private String itemId;
    private String repositoryId;

    private GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder() {}

    public static GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder builder() {
        return new GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder();
    }

    public static GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder builder(final GitHubConvertProjectV2DraftIssueItemToIssueInput from) {
        return new GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .itemId(from.itemId())
                .repositoryId(from.repositoryId());
    }

    public GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitHubConvertProjectV2DraftIssueItemToIssueInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubConvertProjectV2DraftIssueItemToIssueInput build() {
        return new GitHubConvertProjectV2DraftIssueItemToIssueInput(clientMutationId, itemId, repositoryId);
    }
}
