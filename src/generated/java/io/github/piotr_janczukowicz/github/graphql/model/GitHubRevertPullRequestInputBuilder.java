package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRevertPullRequestInputBuilder {

    private String body;
    private String clientMutationId;
    private Boolean draft;
    private String pullRequestId;
    private String title;

    private GitHubRevertPullRequestInputBuilder() {}

    public static GitHubRevertPullRequestInputBuilder builder() {
        return new GitHubRevertPullRequestInputBuilder();
    }

    public static GitHubRevertPullRequestInputBuilder builder(final GitHubRevertPullRequestInput from) {
        return new GitHubRevertPullRequestInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .draft(from.draft())
                .pullRequestId(from.pullRequestId())
                .title(from.title());
    }

    public GitHubRevertPullRequestInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubRevertPullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRevertPullRequestInputBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubRevertPullRequestInputBuilder pullRequestId(final String pullRequestId) {
        this.pullRequestId = pullRequestId;
        return this;
    }

    public GitHubRevertPullRequestInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubRevertPullRequestInput build() {
        return new GitHubRevertPullRequestInput(body, clientMutationId, draft, pullRequestId, title);
    }
}
