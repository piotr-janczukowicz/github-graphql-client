package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubQueryMarketplaceCategoriesFilterBuilder {

    private Boolean excludeEmpty;
    private Boolean excludeSubcategories;
    private List<String> includeCategories;

    private GitHubQueryMarketplaceCategoriesFilterBuilder() {}

    public static GitHubQueryMarketplaceCategoriesFilterBuilder builder() {
        return new GitHubQueryMarketplaceCategoriesFilterBuilder();
    }

    public static GitHubQueryMarketplaceCategoriesFilterBuilder builder(final GitHubQueryMarketplaceCategoriesFilter from) {
        return new GitHubQueryMarketplaceCategoriesFilterBuilder()
                .excludeEmpty(from.excludeEmpty())
                .excludeSubcategories(from.excludeSubcategories())
                .includeCategories(from.includeCategories());
    }

    public GitHubQueryMarketplaceCategoriesFilterBuilder excludeEmpty(final Boolean excludeEmpty) {
        this.excludeEmpty = excludeEmpty;
        return this;
    }

    public GitHubQueryMarketplaceCategoriesFilterBuilder excludeSubcategories(final Boolean excludeSubcategories) {
        this.excludeSubcategories = excludeSubcategories;
        return this;
    }

    public GitHubQueryMarketplaceCategoriesFilterBuilder includeCategories(final List<String> includeCategories) {
        this.includeCategories = includeCategories;
        return this;
    }

    public GitHubQueryMarketplaceCategoriesFilter build() {
        return new GitHubQueryMarketplaceCategoriesFilter(excludeEmpty, excludeSubcategories, includeCategories);
    }
}
