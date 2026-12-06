package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddRelatesToInputBuilder {

    private String clientMutationId;
    private String issueId;
    private String relatedIssueId;

    private GitHubAddRelatesToInputBuilder() {}

    public static GitHubAddRelatesToInputBuilder builder() {
        return new GitHubAddRelatesToInputBuilder();
    }

    public static GitHubAddRelatesToInputBuilder builder(final GitHubAddRelatesToInput from) {
        return new GitHubAddRelatesToInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .relatedIssueId(from.relatedIssueId());
    }

    public GitHubAddRelatesToInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddRelatesToInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubAddRelatesToInputBuilder relatedIssueId(final String relatedIssueId) {
        this.relatedIssueId = relatedIssueId;
        return this;
    }

    public GitHubAddRelatesToInput build() {
        return new GitHubAddRelatesToInput(clientMutationId, issueId, relatedIssueId);
    }
}
