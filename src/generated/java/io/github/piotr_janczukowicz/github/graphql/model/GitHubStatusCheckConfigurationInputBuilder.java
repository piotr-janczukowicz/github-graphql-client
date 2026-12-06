package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStatusCheckConfigurationInputBuilder {

    private String context;
    private Integer integrationId;

    private GitHubStatusCheckConfigurationInputBuilder() {}

    public static GitHubStatusCheckConfigurationInputBuilder builder() {
        return new GitHubStatusCheckConfigurationInputBuilder();
    }

    public static GitHubStatusCheckConfigurationInputBuilder builder(final GitHubStatusCheckConfigurationInput from) {
        return new GitHubStatusCheckConfigurationInputBuilder()
                .context(from.context())
                .integrationId(from.integrationId());
    }

    public GitHubStatusCheckConfigurationInputBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubStatusCheckConfigurationInputBuilder integrationId(final Integer integrationId) {
        this.integrationId = integrationId;
        return this;
    }

    public GitHubStatusCheckConfigurationInput build() {
        return new GitHubStatusCheckConfigurationInput(context, integrationId);
    }
}
