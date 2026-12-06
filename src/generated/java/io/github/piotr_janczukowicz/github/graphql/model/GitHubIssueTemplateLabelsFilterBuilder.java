package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueTemplateLabelsFilterBuilder {

    private GitHubLabelOrder orderBy;

    private GitHubIssueTemplateLabelsFilterBuilder() {}

    public static GitHubIssueTemplateLabelsFilterBuilder builder() {
        return new GitHubIssueTemplateLabelsFilterBuilder();
    }

    public static GitHubIssueTemplateLabelsFilterBuilder builder(final GitHubIssueTemplateLabelsFilter from) {
        return new GitHubIssueTemplateLabelsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubIssueTemplateLabelsFilterBuilder orderBy(final GitHubLabelOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubIssueTemplateLabelsFilter build() {
        return new GitHubIssueTemplateLabelsFilter(orderBy);
    }
}
