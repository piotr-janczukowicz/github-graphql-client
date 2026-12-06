package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubQueryMarketplaceCategoryFilterBuilder {

    private Boolean useTopicAliases;

    private GitHubQueryMarketplaceCategoryFilterBuilder() {}

    public static GitHubQueryMarketplaceCategoryFilterBuilder builder() {
        return new GitHubQueryMarketplaceCategoryFilterBuilder();
    }

    public static GitHubQueryMarketplaceCategoryFilterBuilder builder(final GitHubQueryMarketplaceCategoryFilter from) {
        return new GitHubQueryMarketplaceCategoryFilterBuilder()
                .useTopicAliases(from.useTopicAliases());
    }

    public GitHubQueryMarketplaceCategoryFilterBuilder useTopicAliases(final Boolean useTopicAliases) {
        this.useTopicAliases = useTopicAliases;
        return this;
    }

    public GitHubQueryMarketplaceCategoryFilter build() {
        return new GitHubQueryMarketplaceCategoryFilter(useTopicAliases);
    }
}
