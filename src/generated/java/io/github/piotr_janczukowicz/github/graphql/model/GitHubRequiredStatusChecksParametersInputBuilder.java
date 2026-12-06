package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRequiredStatusChecksParametersInputBuilder {

    private Boolean doNotEnforceOnCreate;
    private List<GitHubStatusCheckConfigurationInput> requiredStatusChecks;
    private Boolean strictRequiredStatusChecksPolicy;

    private GitHubRequiredStatusChecksParametersInputBuilder() {}

    public static GitHubRequiredStatusChecksParametersInputBuilder builder() {
        return new GitHubRequiredStatusChecksParametersInputBuilder();
    }

    public static GitHubRequiredStatusChecksParametersInputBuilder builder(final GitHubRequiredStatusChecksParametersInput from) {
        return new GitHubRequiredStatusChecksParametersInputBuilder()
                .doNotEnforceOnCreate(from.doNotEnforceOnCreate())
                .requiredStatusChecks(from.requiredStatusChecks())
                .strictRequiredStatusChecksPolicy(from.strictRequiredStatusChecksPolicy());
    }

    public GitHubRequiredStatusChecksParametersInputBuilder doNotEnforceOnCreate(final Boolean doNotEnforceOnCreate) {
        this.doNotEnforceOnCreate = doNotEnforceOnCreate;
        return this;
    }

    public GitHubRequiredStatusChecksParametersInputBuilder requiredStatusChecks(final List<GitHubStatusCheckConfigurationInput> requiredStatusChecks) {
        this.requiredStatusChecks = requiredStatusChecks;
        return this;
    }

    public GitHubRequiredStatusChecksParametersInputBuilder strictRequiredStatusChecksPolicy(final Boolean strictRequiredStatusChecksPolicy) {
        this.strictRequiredStatusChecksPolicy = strictRequiredStatusChecksPolicy;
        return this;
    }

    public GitHubRequiredStatusChecksParametersInput build() {
        return new GitHubRequiredStatusChecksParametersInput(doNotEnforceOnCreate, requiredStatusChecks, strictRequiredStatusChecksPolicy);
    }
}
