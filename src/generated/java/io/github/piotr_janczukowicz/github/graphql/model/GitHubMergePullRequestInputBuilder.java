package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMergePullRequestInputBuilder {

    private String authorEmail;
    private String clientMutationId;
    private String commitBody;
    private String commitHeadline;
    private String expectedHeadOid;
    private GitHubPullRequestMergeMethod mergeMethod;
    private String pullRequestId;

    private GitHubMergePullRequestInputBuilder() {}

    public static GitHubMergePullRequestInputBuilder builder() {
        return new GitHubMergePullRequestInputBuilder();
    }

    public static GitHubMergePullRequestInputBuilder builder(final GitHubMergePullRequestInput from) {
        return new GitHubMergePullRequestInputBuilder()
                .authorEmail(from.authorEmail())
                .clientMutationId(from.clientMutationId())
                .commitBody(from.commitBody())
                .commitHeadline(from.commitHeadline())
                .expectedHeadOid(from.expectedHeadOid())
                .mergeMethod(from.mergeMethod())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubMergePullRequestInputBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitHubMergePullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMergePullRequestInputBuilder commitBody(final String commitBody) {
        this.commitBody = commitBody;
        return this;
    }

    public GitHubMergePullRequestInputBuilder commitHeadline(final String commitHeadline) {
        this.commitHeadline = commitHeadline;
        return this;
    }

    public GitHubMergePullRequestInputBuilder expectedHeadOid(final String expectedHeadOid) {
        this.expectedHeadOid = expectedHeadOid;
        return this;
    }

    public GitHubMergePullRequestInputBuilder mergeMethod(final GitHubPullRequestMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubMergePullRequestInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubMergePullRequestInput build() {
        return new GitHubMergePullRequestInput(authorEmail, clientMutationId, commitBody, commitHeadline, expectedHeadOid, mergeMethod, pullRequestId);
    }
}
