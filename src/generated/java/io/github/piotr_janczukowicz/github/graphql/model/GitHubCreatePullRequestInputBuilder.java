package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatePullRequestInputBuilder {

    private String baseRefName;
    private String body;
    private String clientMutationId;
    private Boolean draft;
    private String headRefName;
    private String headRepositoryId;
    private Boolean maintainerCanModify;
    private String repositoryId;
    private String title;

    private GitHubCreatePullRequestInputBuilder() {}

    public static GitHubCreatePullRequestInputBuilder builder() {
        return new GitHubCreatePullRequestInputBuilder();
    }

    public static GitHubCreatePullRequestInputBuilder builder(final GitHubCreatePullRequestInput from) {
        return new GitHubCreatePullRequestInputBuilder()
                .baseRefName(from.baseRefName())
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .draft(from.draft())
                .headRefName(from.headRefName())
                .headRepositoryId(from.headRepositoryId())
                .maintainerCanModify(from.maintainerCanModify())
                .repositoryId(from.repositoryId())
                .title(from.title());
    }

    public GitHubCreatePullRequestInputBuilder baseRefName(final String baseRefName) {
        this.baseRefName = baseRefName;
        return this;
    }

    public GitHubCreatePullRequestInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreatePullRequestInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreatePullRequestInputBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitHubCreatePullRequestInputBuilder headRefName(final String headRefName) {
        this.headRefName = headRefName;
        return this;
    }

    public GitHubCreatePullRequestInputBuilder headRepositoryId(final String headRepositoryId) {
        this.headRepositoryId = headRepositoryId;
        return this;
    }

    public GitHubCreatePullRequestInputBuilder maintainerCanModify(final Boolean maintainerCanModify) {
        this.maintainerCanModify = maintainerCanModify;
        return this;
    }

    public GitHubCreatePullRequestInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreatePullRequestInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubCreatePullRequestInput build() {
        return new GitHubCreatePullRequestInput(baseRefName, body, clientMutationId, draft, headRefName, headRepositoryId, maintainerCanModify, repositoryId, title);
    }
}
