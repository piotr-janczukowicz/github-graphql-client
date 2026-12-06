package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveCloseIssueReferencesInputBuilder {

    private String clientMutationId;
    private String issueId;
    private List<String> pullRequestIds;

    private GitHubRemoveCloseIssueReferencesInputBuilder() {}

    public static GitHubRemoveCloseIssueReferencesInputBuilder builder() {
        return new GitHubRemoveCloseIssueReferencesInputBuilder();
    }

    public static GitHubRemoveCloseIssueReferencesInputBuilder builder(final GitHubRemoveCloseIssueReferencesInput from) {
        return new GitHubRemoveCloseIssueReferencesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .issueId(from.issueId())
                .pullRequestIds(from.pullRequestIds());
    }

    public GitHubRemoveCloseIssueReferencesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveCloseIssueReferencesInputBuilder issueId(final String issueId) {
        this.issueId = issueId;
        return this;
    }

    public GitHubRemoveCloseIssueReferencesInputBuilder pullRequestIds(final List<String> pullRequestIds) {
        this.pullRequestIds = pullRequestIds;
        return this;
    }

    public GitHubRemoveCloseIssueReferencesInput build() {
        return new GitHubRemoveCloseIssueReferencesInput(clientMutationId, issueId, pullRequestIds);
    }
}
