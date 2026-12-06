package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubQueryMarketplaceListingsFilterBuilder {

    private String adminId;
    private Boolean allStates;
    private String categorySlug;
    private String organizationId;
    private Boolean primaryCategoryOnly;
    private List<String> slugs;
    private Boolean useTopicAliases;
    private Boolean viewerCanAdmin;
    private Boolean withFreeTrialsOnly;

    private GitHubQueryMarketplaceListingsFilterBuilder() {}

    public static GitHubQueryMarketplaceListingsFilterBuilder builder() {
        return new GitHubQueryMarketplaceListingsFilterBuilder();
    }

    public static GitHubQueryMarketplaceListingsFilterBuilder builder(final GitHubQueryMarketplaceListingsFilter from) {
        return new GitHubQueryMarketplaceListingsFilterBuilder()
                .adminId(from.adminId())
                .allStates(from.allStates())
                .categorySlug(from.categorySlug())
                .organizationId(from.organizationId())
                .primaryCategoryOnly(from.primaryCategoryOnly())
                .slugs(from.slugs())
                .useTopicAliases(from.useTopicAliases())
                .viewerCanAdmin(from.viewerCanAdmin())
                .withFreeTrialsOnly(from.withFreeTrialsOnly());
    }

    public GitHubQueryMarketplaceListingsFilterBuilder adminId(final String adminId) {
        this.adminId = adminId;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilterBuilder allStates(final Boolean allStates) {
        this.allStates = allStates;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilterBuilder categorySlug(final String categorySlug) {
        this.categorySlug = categorySlug;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilterBuilder organizationId(final String organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilterBuilder primaryCategoryOnly(final Boolean primaryCategoryOnly) {
        this.primaryCategoryOnly = primaryCategoryOnly;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilterBuilder slugs(final List<String> slugs) {
        this.slugs = slugs;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilterBuilder useTopicAliases(final Boolean useTopicAliases) {
        this.useTopicAliases = useTopicAliases;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilterBuilder viewerCanAdmin(final Boolean viewerCanAdmin) {
        this.viewerCanAdmin = viewerCanAdmin;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilterBuilder withFreeTrialsOnly(final Boolean withFreeTrialsOnly) {
        this.withFreeTrialsOnly = withFreeTrialsOnly;
        return this;
    }

    public GitHubQueryMarketplaceListingsFilter build() {
        return new GitHubQueryMarketplaceListingsFilter(adminId, allStates, categorySlug, organizationId, primaryCategoryOnly, slugs, useTopicAliases, viewerCanAdmin, withFreeTrialsOnly);
    }
}
