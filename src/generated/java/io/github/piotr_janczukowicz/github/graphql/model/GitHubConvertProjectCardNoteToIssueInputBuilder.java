package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubConvertProjectCardNoteToIssueInputBuilder {

    private String body;
    private String clientMutationId;
    private String projectCardId;
    private String repositoryId;
    private String title;

    private GitHubConvertProjectCardNoteToIssueInputBuilder() {}

    public static GitHubConvertProjectCardNoteToIssueInputBuilder builder() {
        return new GitHubConvertProjectCardNoteToIssueInputBuilder();
    }

    public static GitHubConvertProjectCardNoteToIssueInputBuilder builder(final GitHubConvertProjectCardNoteToIssueInput from) {
        return new GitHubConvertProjectCardNoteToIssueInputBuilder()
                .body(from.body())
                .clientMutationId(from.clientMutationId())
                .projectCardId(from.projectCardId())
                .repositoryId(from.repositoryId())
                .title(from.title());
    }

    public GitHubConvertProjectCardNoteToIssueInputBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubConvertProjectCardNoteToIssueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubConvertProjectCardNoteToIssueInputBuilder projectCardId(final String projectCardId) {
        this.projectCardId = projectCardId;
        return this;
    }

    public GitHubConvertProjectCardNoteToIssueInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubConvertProjectCardNoteToIssueInputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubConvertProjectCardNoteToIssueInput build() {
        return new GitHubConvertProjectCardNoteToIssueInput(body, clientMutationId, projectCardId, repositoryId, title);
    }
}
