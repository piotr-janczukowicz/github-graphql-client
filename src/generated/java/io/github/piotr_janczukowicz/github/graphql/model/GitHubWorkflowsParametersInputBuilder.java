package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubWorkflowsParametersInputBuilder {

    private Boolean doNotEnforceOnCreate;
    private List<GitHubWorkflowFileReferenceInput> workflows;

    private GitHubWorkflowsParametersInputBuilder() {}

    public static GitHubWorkflowsParametersInputBuilder builder() {
        return new GitHubWorkflowsParametersInputBuilder();
    }

    public static GitHubWorkflowsParametersInputBuilder builder(final GitHubWorkflowsParametersInput from) {
        return new GitHubWorkflowsParametersInputBuilder()
                .doNotEnforceOnCreate(from.doNotEnforceOnCreate())
                .workflows(from.workflows());
    }

    public GitHubWorkflowsParametersInputBuilder doNotEnforceOnCreate(final Boolean doNotEnforceOnCreate) {
        this.doNotEnforceOnCreate = doNotEnforceOnCreate;
        return this;
    }

    public GitHubWorkflowsParametersInputBuilder workflows(final List<GitHubWorkflowFileReferenceInput> workflows) {
        this.workflows = workflows;
        return this;
    }

    public GitHubWorkflowsParametersInput build() {
        return new GitHubWorkflowsParametersInput(doNotEnforceOnCreate, workflows);
    }
}
