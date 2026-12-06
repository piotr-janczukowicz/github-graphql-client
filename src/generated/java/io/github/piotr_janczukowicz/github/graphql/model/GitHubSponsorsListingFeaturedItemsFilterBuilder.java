package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSponsorsListingFeaturedItemsFilterBuilder {

    private List<GitHubSponsorsListingFeaturedItemFeatureableType> featureableTypes;

    private GitHubSponsorsListingFeaturedItemsFilterBuilder() {}

    public static GitHubSponsorsListingFeaturedItemsFilterBuilder builder() {
        return new GitHubSponsorsListingFeaturedItemsFilterBuilder();
    }

    public static GitHubSponsorsListingFeaturedItemsFilterBuilder builder(final GitHubSponsorsListingFeaturedItemsFilter from) {
        return new GitHubSponsorsListingFeaturedItemsFilterBuilder()
                .featureableTypes(from.featureableTypes());
    }

    public GitHubSponsorsListingFeaturedItemsFilterBuilder featureableTypes(final List<GitHubSponsorsListingFeaturedItemFeatureableType> featureableTypes) {
        this.featureableTypes = featureableTypes;
        return this;
    }

    public GitHubSponsorsListingFeaturedItemsFilter build() {
        return new GitHubSponsorsListingFeaturedItemsFilter(featureableTypes);
    }
}
