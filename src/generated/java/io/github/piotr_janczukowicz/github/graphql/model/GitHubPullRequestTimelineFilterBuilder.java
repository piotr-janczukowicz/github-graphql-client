package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubPullRequestTimelineFilterBuilder {

    private Instant since;

    private GitHubPullRequestTimelineFilterBuilder() {}

    public static GitHubPullRequestTimelineFilterBuilder builder() {
        return new GitHubPullRequestTimelineFilterBuilder();
    }

    public static GitHubPullRequestTimelineFilterBuilder builder(final GitHubPullRequestTimelineFilter from) {
        return new GitHubPullRequestTimelineFilterBuilder()
                .since(from.since());
    }

    public GitHubPullRequestTimelineFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubPullRequestTimelineFilter build() {
        return new GitHubPullRequestTimelineFilter(since);
    }
}
