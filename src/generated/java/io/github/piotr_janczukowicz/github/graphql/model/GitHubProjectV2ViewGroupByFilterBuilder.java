package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ViewGroupByFilterBuilder {

    private GitHubProjectV2FieldOrder orderBy;

    private GitHubProjectV2ViewGroupByFilterBuilder() {}

    public static GitHubProjectV2ViewGroupByFilterBuilder builder() {
        return new GitHubProjectV2ViewGroupByFilterBuilder();
    }

    public static GitHubProjectV2ViewGroupByFilterBuilder builder(final GitHubProjectV2ViewGroupByFilter from) {
        return new GitHubProjectV2ViewGroupByFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ViewGroupByFilterBuilder orderBy(final GitHubProjectV2FieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ViewGroupByFilter build() {
        return new GitHubProjectV2ViewGroupByFilter(orderBy);
    }
}
