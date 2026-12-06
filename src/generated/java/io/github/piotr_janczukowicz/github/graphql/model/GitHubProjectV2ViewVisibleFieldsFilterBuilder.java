package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ViewVisibleFieldsFilterBuilder {

    private GitHubProjectV2FieldOrder orderBy;

    private GitHubProjectV2ViewVisibleFieldsFilterBuilder() {}

    public static GitHubProjectV2ViewVisibleFieldsFilterBuilder builder() {
        return new GitHubProjectV2ViewVisibleFieldsFilterBuilder();
    }

    public static GitHubProjectV2ViewVisibleFieldsFilterBuilder builder(final GitHubProjectV2ViewVisibleFieldsFilter from) {
        return new GitHubProjectV2ViewVisibleFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ViewVisibleFieldsFilterBuilder orderBy(final GitHubProjectV2FieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ViewVisibleFieldsFilter build() {
        return new GitHubProjectV2ViewVisibleFieldsFilter(orderBy);
    }
}
