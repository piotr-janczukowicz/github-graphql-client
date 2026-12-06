package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateProjectV2ViewInputBuilder {

    private String clientMutationId;
    private GitHubProjectV2ViewConfigurationInput configuration;
    private String filter;
    private GitHubProjectV2ViewLayout layout;
    private String name;
    private String viewId;

    private GitHubUpdateProjectV2ViewInputBuilder() {}

    public static GitHubUpdateProjectV2ViewInputBuilder builder() {
        return new GitHubUpdateProjectV2ViewInputBuilder();
    }

    public static GitHubUpdateProjectV2ViewInputBuilder builder(final GitHubUpdateProjectV2ViewInput from) {
        return new GitHubUpdateProjectV2ViewInputBuilder()
                .clientMutationId(from.clientMutationId())
                .configuration(from.configuration())
                .filter(from.filter())
                .layout(from.layout())
                .name(from.name())
                .viewId(from.viewId());
    }

    public GitHubUpdateProjectV2ViewInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateProjectV2ViewInputBuilder configuration(final GitHubProjectV2ViewConfigurationInput configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitHubUpdateProjectV2ViewInputBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitHubUpdateProjectV2ViewInputBuilder layout(final GitHubProjectV2ViewLayout layout) {
        this.layout = layout;
        return this;
    }

    public GitHubUpdateProjectV2ViewInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateProjectV2ViewInputBuilder viewId(final String viewId) {
        this.viewId = viewId;
        return this;
    }

    public GitHubUpdateProjectV2ViewInput build() {
        return new GitHubUpdateProjectV2ViewInput(clientMutationId, configuration, filter, layout, name, viewId);
    }
}
