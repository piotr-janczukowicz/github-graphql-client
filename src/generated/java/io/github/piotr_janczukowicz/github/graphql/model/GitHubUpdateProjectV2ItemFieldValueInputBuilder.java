package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateProjectV2ItemFieldValueInputBuilder {

    private String clientMutationId;
    private String fieldId;
    private String itemId;
    private String projectId;
    private GitHubProjectV2FieldValue value;

    private GitHubUpdateProjectV2ItemFieldValueInputBuilder() {}

    public static GitHubUpdateProjectV2ItemFieldValueInputBuilder builder() {
        return new GitHubUpdateProjectV2ItemFieldValueInputBuilder();
    }

    public static GitHubUpdateProjectV2ItemFieldValueInputBuilder builder(final GitHubUpdateProjectV2ItemFieldValueInput from) {
        return new GitHubUpdateProjectV2ItemFieldValueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fieldId(from.fieldId())
                .itemId(from.itemId())
                .projectId(from.projectId())
                .value(from.value());
    }

    public GitHubUpdateProjectV2ItemFieldValueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectV2ItemFieldValueInputBuilder fieldId(final String fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubUpdateProjectV2ItemFieldValueInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitHubUpdateProjectV2ItemFieldValueInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUpdateProjectV2ItemFieldValueInputBuilder value(final GitHubProjectV2FieldValue value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateProjectV2ItemFieldValueInput build() {
        return new GitHubUpdateProjectV2ItemFieldValueInput(clientMutationId, fieldId, itemId, projectId, value);
    }
}
