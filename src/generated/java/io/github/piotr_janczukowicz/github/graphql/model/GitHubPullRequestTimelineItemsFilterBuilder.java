package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPullRequestTimelineItemsFilterBuilder {

    private List<GitHubPullRequestTimelineItemsItemType> itemTypes;
    private Instant since;
    private Integer skip;

    private GitHubPullRequestTimelineItemsFilterBuilder() {}

    public static GitHubPullRequestTimelineItemsFilterBuilder builder() {
        return new GitHubPullRequestTimelineItemsFilterBuilder();
    }

    public static GitHubPullRequestTimelineItemsFilterBuilder builder(final GitHubPullRequestTimelineItemsFilter from) {
        return new GitHubPullRequestTimelineItemsFilterBuilder()
                .itemTypes(from.itemTypes())
                .since(from.since())
                .skip(from.skip());
    }

    public GitHubPullRequestTimelineItemsFilterBuilder itemTypes(final List<GitHubPullRequestTimelineItemsItemType> itemTypes) {
        this.itemTypes = itemTypes;
        return this;
    }

    public GitHubPullRequestTimelineItemsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubPullRequestTimelineItemsFilterBuilder skip(final Integer skip) {
        this.skip = skip;
        return this;
    }

    public GitHubPullRequestTimelineItemsFilter build() {
        return new GitHubPullRequestTimelineItemsFilter(itemTypes, since, skip);
    }
}
