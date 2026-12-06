package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestHovercardFilterBuilder {

    private Boolean includeNotificationContexts;

    private GitHubPullRequestHovercardFilterBuilder() {}

    public static GitHubPullRequestHovercardFilterBuilder builder() {
        return new GitHubPullRequestHovercardFilterBuilder();
    }

    public static GitHubPullRequestHovercardFilterBuilder builder(final GitHubPullRequestHovercardFilter from) {
        return new GitHubPullRequestHovercardFilterBuilder()
                .includeNotificationContexts(from.includeNotificationContexts());
    }

    public GitHubPullRequestHovercardFilterBuilder includeNotificationContexts(final Boolean includeNotificationContexts) {
        this.includeNotificationContexts = includeNotificationContexts;
        return this;
    }

    public GitHubPullRequestHovercardFilter build() {
        return new GitHubPullRequestHovercardFilter(includeNotificationContexts);
    }
}
