package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateRefsInputBuilder {

    private String clientMutationId;
    private List<GitHubRefUpdate> refUpdates;
    private String repositoryId;

    private GitHubUpdateRefsInputBuilder() {}

    public static GitHubUpdateRefsInputBuilder builder() {
        return new GitHubUpdateRefsInputBuilder();
    }

    public static GitHubUpdateRefsInputBuilder builder(final GitHubUpdateRefsInput from) {
        return new GitHubUpdateRefsInputBuilder()
                .clientMutationId(from.clientMutationId())
                .refUpdates(from.refUpdates())
                .repositoryId(from.repositoryId());
    }

    public GitHubUpdateRefsInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateRefsInputBuilder refUpdates(final List<GitHubRefUpdate> refUpdates) {
        this.refUpdates = refUpdates;
        return this;
    }

    public GitHubUpdateRefsInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUpdateRefsInput build() {
        return new GitHubUpdateRefsInput(clientMutationId, refUpdates, repositoryId);
    }
}
