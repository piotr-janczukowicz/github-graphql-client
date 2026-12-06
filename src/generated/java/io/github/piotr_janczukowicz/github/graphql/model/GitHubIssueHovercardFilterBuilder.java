package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueHovercardFilterBuilder {

    private Boolean includeNotificationContexts;

    private GitHubIssueHovercardFilterBuilder() {}

    public static GitHubIssueHovercardFilterBuilder builder() {
        return new GitHubIssueHovercardFilterBuilder();
    }

    public static GitHubIssueHovercardFilterBuilder builder(final GitHubIssueHovercardFilter from) {
        return new GitHubIssueHovercardFilterBuilder()
                .includeNotificationContexts(from.includeNotificationContexts());
    }

    public GitHubIssueHovercardFilterBuilder includeNotificationContexts(final Boolean includeNotificationContexts) {
        this.includeNotificationContexts = includeNotificationContexts;
        return this;
    }

    public GitHubIssueHovercardFilter build() {
        return new GitHubIssueHovercardFilter(includeNotificationContexts);
    }
}
