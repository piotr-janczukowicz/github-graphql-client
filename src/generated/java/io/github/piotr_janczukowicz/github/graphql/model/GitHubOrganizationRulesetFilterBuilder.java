package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationRulesetFilterBuilder {

    private Boolean includeParents;

    private GitHubOrganizationRulesetFilterBuilder() {}

    public static GitHubOrganizationRulesetFilterBuilder builder() {
        return new GitHubOrganizationRulesetFilterBuilder();
    }

    public static GitHubOrganizationRulesetFilterBuilder builder(final GitHubOrganizationRulesetFilter from) {
        return new GitHubOrganizationRulesetFilterBuilder()
                .includeParents(from.includeParents());
    }

    public GitHubOrganizationRulesetFilterBuilder includeParents(final Boolean includeParents) {
        this.includeParents = includeParents;
        return this;
    }

    public GitHubOrganizationRulesetFilter build() {
        return new GitHubOrganizationRulesetFilter(includeParents);
    }
}
