package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubProjectV2ItemFieldValuesFilterBuilder {

    private GitHubProjectV2ItemFieldValueOrder orderBy;

    private GitHubProjectV2ItemFieldValuesFilterBuilder() {}

    public static GitHubProjectV2ItemFieldValuesFilterBuilder builder() {
        return new GitHubProjectV2ItemFieldValuesFilterBuilder();
    }

    public static GitHubProjectV2ItemFieldValuesFilterBuilder builder(final GitHubProjectV2ItemFieldValuesFilter from) {
        return new GitHubProjectV2ItemFieldValuesFilterBuilder()
                .orderBy(from.orderBy());
    }

    public GitHubProjectV2ItemFieldValuesFilterBuilder orderBy(final GitHubProjectV2ItemFieldValueOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubProjectV2ItemFieldValuesFilter build() {
        return new GitHubProjectV2ItemFieldValuesFilter(orderBy);
    }
}
