package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ViewFieldsFilterBuilder {

    private GitHubProjectV2FieldOrder orderBy;

    private GitHubProjectV2ViewFieldsFilterBuilder() {}

    public static GitHubProjectV2ViewFieldsFilterBuilder builder() {
        return new GitHubProjectV2ViewFieldsFilterBuilder();
    }

    public static GitHubProjectV2ViewFieldsFilterBuilder builder(final GitHubProjectV2ViewFieldsFilter from) {
        return new GitHubProjectV2ViewFieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ViewFieldsFilterBuilder orderBy(final GitHubProjectV2FieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ViewFieldsFilter build() {
        return new GitHubProjectV2ViewFieldsFilter(orderBy);
    }
}
