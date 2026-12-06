package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteProjectV2FieldInputBuilder {

    private String clientMutationId;
    private String fieldId;

    private GitHubDeleteProjectV2FieldInputBuilder() {}

    public static GitHubDeleteProjectV2FieldInputBuilder builder() {
        return new GitHubDeleteProjectV2FieldInputBuilder();
    }

    public static GitHubDeleteProjectV2FieldInputBuilder builder(final GitHubDeleteProjectV2FieldInput from) {
        return new GitHubDeleteProjectV2FieldInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fieldId(from.fieldId());
    }

    public GitHubDeleteProjectV2FieldInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteProjectV2FieldInputBuilder fieldId(final String fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubDeleteProjectV2FieldInput build() {
        return new GitHubDeleteProjectV2FieldInput(clientMutationId, fieldId);
    }
}
