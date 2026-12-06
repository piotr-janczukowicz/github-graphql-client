package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLabelableLabelsFilterBuilder {

    private GitHubLabelOrder orderBy;

    private GitHubLabelableLabelsFilterBuilder() {}

    public static GitHubLabelableLabelsFilterBuilder builder() {
        return new GitHubLabelableLabelsFilterBuilder();
    }

    public static GitHubLabelableLabelsFilterBuilder builder(final GitHubLabelableLabelsFilter from) {
        return new GitHubLabelableLabelsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubLabelableLabelsFilterBuilder orderBy(final GitHubLabelOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubLabelableLabelsFilter build() {
        return new GitHubLabelableLabelsFilter(orderBy);
    }
}
