package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubIssueTimelineItemsFilterBuilder {

    private List<GitHubIssueTimelineItemsItemType> itemTypes;
    private Instant since;
    private Integer skip;

    private GitHubIssueTimelineItemsFilterBuilder() {}

    public static GitHubIssueTimelineItemsFilterBuilder builder() {
        return new GitHubIssueTimelineItemsFilterBuilder();
    }

    public static GitHubIssueTimelineItemsFilterBuilder builder(final GitHubIssueTimelineItemsFilter from) {
        return new GitHubIssueTimelineItemsFilterBuilder()
                .itemTypes(from.itemTypes())
                .since(from.since())
                .skip(from.skip());
    }

    public GitHubIssueTimelineItemsFilterBuilder itemTypes(final List<GitHubIssueTimelineItemsItemType> itemTypes) {
        this.itemTypes = itemTypes;
        return this;
    }

    public GitHubIssueTimelineItemsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubIssueTimelineItemsFilterBuilder skip(final Integer skip) {
        this.skip = skip;
        return this;
    }

    public GitHubIssueTimelineItemsFilter build() {
        return new GitHubIssueTimelineItemsFilter(itemTypes, since, skip);
    }
}
