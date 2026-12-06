package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPromoteRepositoryCustomPropertyInputBuilder {

    private String clientMutationId;
    private String repositoryCustomPropertyId;

    private GitHubPromoteRepositoryCustomPropertyInputBuilder() {}

    public static GitHubPromoteRepositoryCustomPropertyInputBuilder builder() {
        return new GitHubPromoteRepositoryCustomPropertyInputBuilder();
    }

    public static GitHubPromoteRepositoryCustomPropertyInputBuilder builder(final GitHubPromoteRepositoryCustomPropertyInput from) {
        return new GitHubPromoteRepositoryCustomPropertyInputBuilder()
                .clientMutationId(from.clientMutationId())
                .repositoryCustomPropertyId(from.repositoryCustomPropertyId());
    }

    public GitHubPromoteRepositoryCustomPropertyInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubPromoteRepositoryCustomPropertyInputBuilder repositoryCustomPropertyId(final String repositoryCustomPropertyId) {
        this.repositoryCustomPropertyId = repositoryCustomPropertyId;
        return this;
    }

    public GitHubPromoteRepositoryCustomPropertyInput build() {
        return new GitHubPromoteRepositoryCustomPropertyInput(clientMutationId, repositoryCustomPropertyId);
    }
}
