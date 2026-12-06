package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnablePullRequestAutoMergeInputBuilder {

    private String authorEmail;
    private String clientMutationId;
    private String commitBody;
    private String commitHeadline;
    private String expectedHeadOid;
    private Boolean includeStack;
    private GitHubPullRequestMergeMethod mergeMethod;
    private String pullRequestId;

    private GitHubEnablePullRequestAutoMergeInputBuilder() {}

    public static GitHubEnablePullRequestAutoMergeInputBuilder builder() {
        return new GitHubEnablePullRequestAutoMergeInputBuilder();
    }

    public static GitHubEnablePullRequestAutoMergeInputBuilder builder(final GitHubEnablePullRequestAutoMergeInput from) {
        return new GitHubEnablePullRequestAutoMergeInputBuilder()
                .authorEmail(from.authorEmail())
                .clientMutationId(from.clientMutationId())
                .commitBody(from.commitBody())
                .commitHeadline(from.commitHeadline())
                .expectedHeadOid(from.expectedHeadOid())
                .includeStack(from.includeStack())
                .mergeMethod(from.mergeMethod())
                .pullRequestId(from.pullRequestId());
    }

    public GitHubEnablePullRequestAutoMergeInputBuilder authorEmail(final String authorEmail) {
        this.authorEmail = authorEmail;
        return this;
    }

    public GitHubEnablePullRequestAutoMergeInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubEnablePullRequestAutoMergeInputBuilder commitBody(final String commitBody) {
        this.commitBody = commitBody;
        return this;
    }

    public GitHubEnablePullRequestAutoMergeInputBuilder commitHeadline(final String commitHeadline) {
        this.commitHeadline = commitHeadline;
        return this;
    }

    public GitHubEnablePullRequestAutoMergeInputBuilder expectedHeadOid(final String expectedHeadOid) {
        this.expectedHeadOid = expectedHeadOid;
        return this;
    }

    public GitHubEnablePullRequestAutoMergeInputBuilder includeStack(final Boolean includeStack) {
        this.includeStack = includeStack;
        return this;
    }

    public GitHubEnablePullRequestAutoMergeInputBuilder mergeMethod(final GitHubPullRequestMergeMethod mergeMethod) {
        this.mergeMethod = mergeMethod;
        return this;
    }

    public GitHubEnablePullRequestAutoMergeInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubEnablePullRequestAutoMergeInput build() {
        return new GitHubEnablePullRequestAutoMergeInput(authorEmail, clientMutationId, commitBody, commitHeadline, expectedHeadOid, includeStack, mergeMethod, pullRequestId);
    }
}
