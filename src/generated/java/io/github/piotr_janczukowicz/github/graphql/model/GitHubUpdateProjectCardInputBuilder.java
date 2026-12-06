package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateProjectCardInputBuilder {

    private String clientMutationId;
    private Boolean isArchived;
    private String note;
    private String projectCardId;

    private GitHubUpdateProjectCardInputBuilder() {}

    public static GitHubUpdateProjectCardInputBuilder builder() {
        return new GitHubUpdateProjectCardInputBuilder();
    }

    public static GitHubUpdateProjectCardInputBuilder builder(final GitHubUpdateProjectCardInput from) {
        return new GitHubUpdateProjectCardInputBuilder()
                .clientMutationId(from.clientMutationId())
                .isArchived(from.isArchived())
                .note(from.note())
                .projectCardId(from.projectCardId());
    }

    public GitHubUpdateProjectCardInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectCardInputBuilder isArchived(final Boolean isArchived) {
        this.isArchived = isArchived;
        return this;
    }

    public GitHubUpdateProjectCardInputBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubUpdateProjectCardInputBuilder projectCardId(final String projectCardId) {
        this.projectCardId = projectCardId;
        return this;
    }

    public GitHubUpdateProjectCardInput build() {
        return new GitHubUpdateProjectCardInput(clientMutationId, isArchived, note, projectCardId);
    }
}
