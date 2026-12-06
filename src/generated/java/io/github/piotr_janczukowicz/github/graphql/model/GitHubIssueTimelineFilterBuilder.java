package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubIssueTimelineFilterBuilder {

    private Instant since;

    private GitHubIssueTimelineFilterBuilder() {}

    public static GitHubIssueTimelineFilterBuilder builder() {
        return new GitHubIssueTimelineFilterBuilder();
    }

    public static GitHubIssueTimelineFilterBuilder builder(final GitHubIssueTimelineFilter from) {
        return new GitHubIssueTimelineFilterBuilder()
                .since(from.since());
    }

    public GitHubIssueTimelineFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubIssueTimelineFilter build() {
        return new GitHubIssueTimelineFilter(since);
    }
}
