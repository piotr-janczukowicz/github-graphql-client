package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ViewVerticalGroupByFilterBuilder {

    private GitHubProjectV2FieldOrder orderBy;

    private GitHubProjectV2ViewVerticalGroupByFilterBuilder() {}

    public static GitHubProjectV2ViewVerticalGroupByFilterBuilder builder() {
        return new GitHubProjectV2ViewVerticalGroupByFilterBuilder();
    }

    public static GitHubProjectV2ViewVerticalGroupByFilterBuilder builder(final GitHubProjectV2ViewVerticalGroupByFilter from) {
        return new GitHubProjectV2ViewVerticalGroupByFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ViewVerticalGroupByFilterBuilder orderBy(final GitHubProjectV2FieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ViewVerticalGroupByFilter build() {
        return new GitHubProjectV2ViewVerticalGroupByFilter(orderBy);
    }
}
