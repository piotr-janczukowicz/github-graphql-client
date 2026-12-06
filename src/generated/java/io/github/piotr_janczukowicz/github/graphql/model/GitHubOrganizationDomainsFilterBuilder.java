package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationDomainsFilterBuilder {

    private Boolean isApproved;
    private Boolean isVerified;
    private GitHubVerifiableDomainOrder orderBy;

    private GitHubOrganizationDomainsFilterBuilder() {}

    public static GitHubOrganizationDomainsFilterBuilder builder() {
        return new GitHubOrganizationDomainsFilterBuilder();
    }

    public static GitHubOrganizationDomainsFilterBuilder builder(final GitHubOrganizationDomainsFilter from) {
        return new GitHubOrganizationDomainsFilterBuilder()
                .isApproved(from.isApproved())
                .isVerified(from.isVerified())
                .orderBy(from.orderBy());
    }

    public GitHubOrganizationDomainsFilterBuilder isApproved(final Boolean isApproved) {
        this.isApproved = isApproved;
        return this;
    }

    public GitHubOrganizationDomainsFilterBuilder isVerified(final Boolean isVerified) {
        this.isVerified = isVerified;
        return this;
    }

    public GitHubOrganizationDomainsFilterBuilder orderBy(final GitHubVerifiableDomainOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationDomainsFilter build() {
        return new GitHubOrganizationDomainsFilter(isApproved, isVerified, orderBy);
    }
}
