package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateProjectV2ViewInputBuilder {

    private String clientMutationId;
    private GitHubProjectV2ViewConfigurationInput configuration;
    private GitHubProjectV2ViewLayout layout;
    private String name;
    private String projectId;

    private GitHubCreateProjectV2ViewInputBuilder() {}

    public static GitHubCreateProjectV2ViewInputBuilder builder() {
        return new GitHubCreateProjectV2ViewInputBuilder();
    }

    public static GitHubCreateProjectV2ViewInputBuilder builder(final GitHubCreateProjectV2ViewInput from) {
        return new GitHubCreateProjectV2ViewInputBuilder()
                .clientMutationId(from.clientMutationId())
                .configuration(from.configuration())
                .layout(from.layout())
                .name(from.name())
                .projectId(from.projectId());
    }

    public GitHubCreateProjectV2ViewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateProjectV2ViewInputBuilder configuration(final GitHubProjectV2ViewConfigurationInput configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitHubCreateProjectV2ViewInputBuilder layout(final GitHubProjectV2ViewLayout layout) {
        this.layout = layout;
        return this;
    }

    public GitHubCreateProjectV2ViewInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateProjectV2ViewInputBuilder projectId(final String projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitHubCreateProjectV2ViewInput build() {
        return new GitHubCreateProjectV2ViewInput(clientMutationId, configuration, layout, name, projectId);
    }
}
