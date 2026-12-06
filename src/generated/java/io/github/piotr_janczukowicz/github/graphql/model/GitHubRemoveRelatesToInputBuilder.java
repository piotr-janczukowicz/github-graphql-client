package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveRelatesToInputBuilder {

    private String clientMutationId;
    private String issueId;
    private String relatedIssueId;

    private GitHubRemoveRelatesToInputBuilder() {}

    public static GitHubRemoveRelatesToInputBuilder builder() {
        return new GitHubRemoveRelatesToInputBuilder();
    }

    public static GitHubRemoveRelatesToInputBuilder builder(final GitHubRemoveRelatesToInput from) {
        return new GitHubRemoveRelatesToInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .relatedIssueId(from.relatedIssueId());
    }

    public GitHubRemoveRelatesToInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveRelatesToInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubRemoveRelatesToInputBuilder relatedIssueId(final String relatedIssueId) {
        this.relatedIssueId = relatedIssueId;
        return this;
    }

    public GitHubRemoveRelatesToInput build() {
        return new GitHubRemoveRelatesToInput(clientMutationId, issueId, relatedIssueId);
    }
}
