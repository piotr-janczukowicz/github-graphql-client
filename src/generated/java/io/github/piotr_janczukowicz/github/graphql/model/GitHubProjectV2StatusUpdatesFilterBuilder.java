package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2StatusUpdatesFilterBuilder {

    private GitHubProjectV2StatusOrder orderBy;

    private GitHubProjectV2StatusUpdatesFilterBuilder() {}

    public static GitHubProjectV2StatusUpdatesFilterBuilder builder() {
        return new GitHubProjectV2StatusUpdatesFilterBuilder();
    }

    public static GitHubProjectV2StatusUpdatesFilterBuilder builder(final GitHubProjectV2StatusUpdatesFilter from) {
        return new GitHubProjectV2StatusUpdatesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2StatusUpdatesFilterBuilder orderBy(final GitHubProjectV2StatusOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2StatusUpdatesFilter build() {
        return new GitHubProjectV2StatusUpdatesFilter(orderBy);
    }
}
