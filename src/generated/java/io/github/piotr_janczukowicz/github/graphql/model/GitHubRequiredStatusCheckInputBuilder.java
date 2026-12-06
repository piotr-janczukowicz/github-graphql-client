package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRequiredStatusCheckInputBuilder {

    private String appId;
    private String context;

    private GitHubRequiredStatusCheckInputBuilder() {}

    public static GitHubRequiredStatusCheckInputBuilder builder() {
        return new GitHubRequiredStatusCheckInputBuilder();
    }

    public static GitHubRequiredStatusCheckInputBuilder builder(final GitHubRequiredStatusCheckInput from) {
        return new GitHubRequiredStatusCheckInputBuilder()
                .appId(from.appId())
                .context(from.context());
    }

    public GitHubRequiredStatusCheckInputBuilder appId(final String appId) {
        this.appId = appId;
        return this;
    }

    public GitHubRequiredStatusCheckInputBuilder context(final String context) {
        this.context = context;
        return this;
    }

    public GitHubRequiredStatusCheckInput build() {
        return new GitHubRequiredStatusCheckInput(appId, context);
    }
}
