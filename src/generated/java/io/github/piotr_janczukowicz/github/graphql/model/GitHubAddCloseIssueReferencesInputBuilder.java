package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddCloseIssueReferencesInputBuilder {

    private String clientMutationId;
    private String issueId;
    private List<String> pullRequestIds;

    private GitHubAddCloseIssueReferencesInputBuilder() {}

    public static GitHubAddCloseIssueReferencesInputBuilder builder() {
        return new GitHubAddCloseIssueReferencesInputBuilder();
    }

    public static GitHubAddCloseIssueReferencesInputBuilder builder(final GitHubAddCloseIssueReferencesInput from) {
        return new GitHubAddCloseIssueReferencesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .pullRequestIds(from.pullRequestIds());
    }

    public GitHubAddCloseIssueReferencesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddCloseIssueReferencesInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubAddCloseIssueReferencesInputBuilder pullRequestIds(final List<String> pullRequestIds) {
        this.pullRequestIds = pullRequestIds;
        return this;
    }

    public GitHubAddCloseIssueReferencesInput build() {
        return new GitHubAddCloseIssueReferencesInput(clientMutationId, issueId, pullRequestIds);
    }
}
