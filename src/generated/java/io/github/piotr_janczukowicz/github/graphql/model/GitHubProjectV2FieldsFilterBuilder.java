package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2FieldsFilterBuilder {

    private GitHubProjectV2FieldOrder orderBy;

    private GitHubProjectV2FieldsFilterBuilder() {}

    public static GitHubProjectV2FieldsFilterBuilder builder() {
        return new GitHubProjectV2FieldsFilterBuilder();
    }

    public static GitHubProjectV2FieldsFilterBuilder builder(final GitHubProjectV2FieldsFilter from) {
        return new GitHubProjectV2FieldsFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2FieldsFilterBuilder orderBy(final GitHubProjectV2FieldOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2FieldsFilter build() {
        return new GitHubProjectV2FieldsFilter(orderBy);
    }
}
