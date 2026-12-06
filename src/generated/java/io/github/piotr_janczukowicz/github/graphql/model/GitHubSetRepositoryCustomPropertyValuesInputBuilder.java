package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetRepositoryCustomPropertyValuesInputBuilder {

    private String clientMutationId;
    private List<GitHubCustomPropertyValueInput> properties;
    private String repositoryId;

    private GitHubSetRepositoryCustomPropertyValuesInputBuilder() {}

    public static GitHubSetRepositoryCustomPropertyValuesInputBuilder builder() {
        return new GitHubSetRepositoryCustomPropertyValuesInputBuilder();
    }

    public static GitHubSetRepositoryCustomPropertyValuesInputBuilder builder(final GitHubSetRepositoryCustomPropertyValuesInput from) {
        return new GitHubSetRepositoryCustomPropertyValuesInputBuilder()
                .clientMutationId(from.clientMutationId())
                .properties(from.properties())
                .repositoryId(from.repositoryId());
    }

    public GitHubSetRepositoryCustomPropertyValuesInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubSetRepositoryCustomPropertyValuesInputBuilder properties(final List<GitHubCustomPropertyValueInput> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubSetRepositoryCustomPropertyValuesInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubSetRepositoryCustomPropertyValuesInput build() {
        return new GitHubSetRepositoryCustomPropertyValuesInput(clientMutationId, properties, repositoryId);
    }
}
