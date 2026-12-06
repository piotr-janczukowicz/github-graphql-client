package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnpinIssueInputBuilder {

    private String clientMutationId;
    private String issueId;

    private GitHubUnpinIssueInputBuilder() {}

    public static GitHubUnpinIssueInputBuilder builder() {
        return new GitHubUnpinIssueInputBuilder();
    }

    public static GitHubUnpinIssueInputBuilder builder(final GitHubUnpinIssueInput from) {
        return new GitHubUnpinIssueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId());
    }

    public GitHubUnpinIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnpinIssueInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubUnpinIssueInput build() {
        return new GitHubUnpinIssueInput(clientMutationId, issueId);
    }
}
