package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarkProjectV2AsTemplateInputBuilder {

    private String clientMutationId;
    private String projectId;

    private GitHubMarkProjectV2AsTemplateInputBuilder() {}

    public static GitHubMarkProjectV2AsTemplateInputBuilder builder() {
        return new GitHubMarkProjectV2AsTemplateInputBuilder();
    }

    public static GitHubMarkProjectV2AsTemplateInputBuilder builder(final GitHubMarkProjectV2AsTemplateInput from) {
        return new GitHubMarkProjectV2AsTemplateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId());
    }

    public GitHubMarkProjectV2AsTemplateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubMarkProjectV2AsTemplateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubMarkProjectV2AsTemplateInput build() {
        return new GitHubMarkProjectV2AsTemplateInput(clientMutationId, projectId);
    }
}
