package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeploymentOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubDeploymentOrderField field;

    private GitHubDeploymentOrderBuilder() {}

    public static GitHubDeploymentOrderBuilder builder() {
        return new GitHubDeploymentOrderBuilder();
    }

    public static GitHubDeploymentOrderBuilder builder(final GitHubDeploymentOrder from) {
        return new GitHubDeploymentOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubDeploymentOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubDeploymentOrderBuilder field(final GitHubDeploymentOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubDeploymentOrder build() {
        return new GitHubDeploymentOrder(direction, field);
    }
}
