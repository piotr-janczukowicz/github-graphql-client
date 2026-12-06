package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ViewGroupByFieldsFilterBuilder {

    private GitHubProjectV2FieldOrder orderBy;

    private GitHubProjectV2ViewGroupByFieldsFilterBuilder() {}

    public static GitHubProjectV2ViewGroupByFieldsFilterBuilder builder() {
        return new GitHubProjectV2ViewGroupByFieldsFilterBuilder();
    }

    public static GitHubProjectV2ViewGroupByFieldsFilterBuilder builder(final GitHubProjectV2ViewGroupByFieldsFilter from) {
        return new GitHubProjectV2ViewGroupByFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ViewGroupByFieldsFilterBuilder orderBy(final GitHubProjectV2FieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ViewGroupByFieldsFilter build() {
        return new GitHubProjectV2ViewGroupByFieldsFilter(orderBy);
    }
}
