package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMarketplaceListingLogoUrlFilterBuilder {

    private Integer size;

    private GitHubMarketplaceListingLogoUrlFilterBuilder() {}

    public static GitHubMarketplaceListingLogoUrlFilterBuilder builder() {
        return new GitHubMarketplaceListingLogoUrlFilterBuilder();
    }

    public static GitHubMarketplaceListingLogoUrlFilterBuilder builder(final GitHubMarketplaceListingLogoUrlFilter from) {
        return new GitHubMarketplaceListingLogoUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubMarketplaceListingLogoUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubMarketplaceListingLogoUrlFilter build() {
        return new GitHubMarketplaceListingLogoUrlFilter(size);
    }
}
