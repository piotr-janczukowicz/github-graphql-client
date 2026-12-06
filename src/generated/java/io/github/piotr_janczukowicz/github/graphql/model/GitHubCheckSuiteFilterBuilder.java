package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckSuiteFilterBuilder {

    private Integer appId;
    private String checkName;

    private GitHubCheckSuiteFilterBuilder() {}

    public static GitHubCheckSuiteFilterBuilder builder() {
        return new GitHubCheckSuiteFilterBuilder();
    }

    public static GitHubCheckSuiteFilterBuilder builder(final GitHubCheckSuiteFilter from) {
        return new GitHubCheckSuiteFilterBuilder()
                .appId(from.appId())
                .checkName(from.checkName());
    }

    public GitHubCheckSuiteFilterBuilder appId(final Integer appId) {
        this.appId = appId;
        return this;
    }

    public GitHubCheckSuiteFilterBuilder checkName(final String checkName) {
        this.checkName = checkName;
        return this;
    }

    public GitHubCheckSuiteFilter build() {
        return new GitHubCheckSuiteFilter(appId, checkName);
    }
}
