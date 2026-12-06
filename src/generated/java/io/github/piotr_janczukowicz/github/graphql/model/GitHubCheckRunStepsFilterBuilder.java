package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCheckRunStepsFilterBuilder {

    private Integer number;

    private GitHubCheckRunStepsFilterBuilder() {}

    public static GitHubCheckRunStepsFilterBuilder builder() {
        return new GitHubCheckRunStepsFilterBuilder();
    }

    public static GitHubCheckRunStepsFilterBuilder builder(final GitHubCheckRunStepsFilter from) {
        return new GitHubCheckRunStepsFilterBuilder()
                .number(from.number());
    }

    public GitHubCheckRunStepsFilterBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubCheckRunStepsFilter build() {
        return new GitHubCheckRunStepsFilter(number);
    }
}
