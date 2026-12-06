package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ViewsFilterBuilder {

    private GitHubProjectV2ViewOrder orderBy;

    private GitHubProjectV2ViewsFilterBuilder() {}

    public static GitHubProjectV2ViewsFilterBuilder builder() {
        return new GitHubProjectV2ViewsFilterBuilder();
    }

    public static GitHubProjectV2ViewsFilterBuilder builder(final GitHubProjectV2ViewsFilter from) {
        return new GitHubProjectV2ViewsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ViewsFilterBuilder orderBy(final GitHubProjectV2ViewOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ViewsFilter build() {
        return new GitHubProjectV2ViewsFilter(orderBy);
    }
}
