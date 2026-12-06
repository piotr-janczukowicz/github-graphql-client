package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUnmarkProjectV2AsTemplateInputBuilder {

    private String clientMutationId;
    private String projectId;

    private GitHubUnmarkProjectV2AsTemplateInputBuilder() {}

    public static GitHubUnmarkProjectV2AsTemplateInputBuilder builder() {
        return new GitHubUnmarkProjectV2AsTemplateInputBuilder();
    }

    public static GitHubUnmarkProjectV2AsTemplateInputBuilder builder(final GitHubUnmarkProjectV2AsTemplateInput from) {
        return new GitHubUnmarkProjectV2AsTemplateInputBuilder()
                .clientMutationId(from.clientMutationId())
                .projectId(from.projectId());
    }

    public GitHubUnmarkProjectV2AsTemplateInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUnmarkProjectV2AsTemplateInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubUnmarkProjectV2AsTemplateInput build() {
        return new GitHubUnmarkProjectV2AsTemplateInput(clientMutationId, projectId);
    }
}
