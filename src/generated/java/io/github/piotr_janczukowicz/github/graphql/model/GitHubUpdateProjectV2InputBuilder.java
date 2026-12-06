package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateProjectV2InputBuilder {

    private String clientMutationId;
    private Boolean closed;
    private String projectId;
    private Boolean isPublic;
    private String readme;
    private String shortDescription;
    private String title;

    private GitHubUpdateProjectV2InputBuilder() {}

    public static GitHubUpdateProjectV2InputBuilder builder() {
        return new GitHubUpdateProjectV2InputBuilder();
    }

    public static GitHubUpdateProjectV2InputBuilder builder(final GitHubUpdateProjectV2Input from) {
        return new GitHubUpdateProjectV2InputBuilder()
                .clientMutationId(from.clientMutationId())
                .closed(from.closed())
                .projectId(from.projectId())
                .isPublic(from.isPublic())
                .readme(from.readme())
                .shortDescription(from.shortDescription())
                .title(from.title());
    }

    public GitHubUpdateProjectV2InputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectV2InputBuilder closed(final Boolean closed) {
        this.closed = closed;
        return this;
    }

    public GitHubUpdateProjectV2InputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUpdateProjectV2InputBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubUpdateProjectV2InputBuilder readme(final String readme) {
        this.readme = readme;
        return this;
    }

    public GitHubUpdateProjectV2InputBuilder shortDescription(final String shortDescription) {
        this.shortDescription = shortDescription;
        return this;
    }

    public GitHubUpdateProjectV2InputBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitHubUpdateProjectV2Input build() {
        return new GitHubUpdateProjectV2Input(clientMutationId, closed, projectId, isPublic, readme, shortDescription, title);
    }
}
