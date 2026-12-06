package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder {

    private GitHubProjectV2FieldOrder orderBy;

    private GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder() {}

    public static GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder builder() {
        return new GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder();
    }

    public static GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder builder(final GitHubProjectV2ViewVerticalGroupByFieldsFilter from) {
        return new GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ViewVerticalGroupByFieldsFilterBuilder orderBy(final GitHubProjectV2FieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ViewVerticalGroupByFieldsFilter build() {
        return new GitHubProjectV2ViewVerticalGroupByFieldsFilter(orderBy);
    }
}
