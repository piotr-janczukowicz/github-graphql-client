package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddProjectCardInputBuilder {

    private String clientMutationId;
    private String contentId;
    private String note;
    private String projectColumnId;

    private GitHubAddProjectCardInputBuilder() {}

    public static GitHubAddProjectCardInputBuilder builder() {
        return new GitHubAddProjectCardInputBuilder();
    }

    public static GitHubAddProjectCardInputBuilder builder(final GitHubAddProjectCardInput from) {
        return new GitHubAddProjectCardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .contentId(from.contentId())
                .note(from.note())
                .projectColumnId(from.projectColumnId());
    }

    public GitHubAddProjectCardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddProjectCardInputBuilder contentId(final String contentId) {
        this.contentId = contentId;
        return this;
    }

    public GitHubAddProjectCardInputBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubAddProjectCardInputBuilder projectColumnId(final String projectColumnId) {
        this.projectColumnId = projectColumnId;
        return this;
    }

    public GitHubAddProjectCardInput build() {
        return new GitHubAddProjectCardInput(clientMutationId, contentId, note, projectColumnId);
    }
}
