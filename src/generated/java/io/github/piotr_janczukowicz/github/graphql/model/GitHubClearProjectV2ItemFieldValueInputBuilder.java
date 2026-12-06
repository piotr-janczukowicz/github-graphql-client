package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubClearProjectV2ItemFieldValueInputBuilder {

    private String clientMutationId;
    private String fieldId;
    private String itemId;
    private String projectId;

    private GitHubClearProjectV2ItemFieldValueInputBuilder() {}

    public static GitHubClearProjectV2ItemFieldValueInputBuilder builder() {
        return new GitHubClearProjectV2ItemFieldValueInputBuilder();
    }

    public static GitHubClearProjectV2ItemFieldValueInputBuilder builder(final GitHubClearProjectV2ItemFieldValueInput from) {
        return new GitHubClearProjectV2ItemFieldValueInputBuilder()
                .clientMutationId(from.clientMutationId())
                .fieldId(from.fieldId())
                .itemId(from.itemId())
                .projectId(from.projectId());
    }

    public GitHubClearProjectV2ItemFieldValueInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubClearProjectV2ItemFieldValueInputBuilder fieldId(final String fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    public GitHubClearProjectV2ItemFieldValueInputBuilder itemId(final String itemId) {
        this.itemId = itemId;
        return this;
    }

    public GitHubClearProjectV2ItemFieldValueInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubClearProjectV2ItemFieldValueInput build() {
        return new GitHubClearProjectV2ItemFieldValueInput(clientMutationId, fieldId, itemId, projectId);
    }
}
