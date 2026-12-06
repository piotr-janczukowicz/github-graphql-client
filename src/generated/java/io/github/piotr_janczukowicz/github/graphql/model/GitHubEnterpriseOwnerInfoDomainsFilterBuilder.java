package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseOwnerInfoDomainsFilterBuilder {

    private Boolean isApproved;
    private Boolean isVerified;
    private GitHubVerifiableDomainOrder orderBy;

    private GitHubEnterpriseOwnerInfoDomainsFilterBuilder() {}

    public static GitHubEnterpriseOwnerInfoDomainsFilterBuilder builder() {
        return new GitHubEnterpriseOwnerInfoDomainsFilterBuilder();
    }

    public static GitHubEnterpriseOwnerInfoDomainsFilterBuilder builder(final GitHubEnterpriseOwnerInfoDomainsFilter from) {
        return new GitHubEnterpriseOwnerInfoDomainsFilterBuilder()
                .isApproved(from.isApproved())
                .isVerified(from.isVerified())
                .orderBy(from.orderBy());
    }

    public GitHubEnterpriseOwnerInfoDomainsFilterBuilder isApproved(final Boolean isApproved) {
        this.isApproved = isApproved;
        return this;
    }

    public GitHubEnterpriseOwnerInfoDomainsFilterBuilder isVerified(final Boolean isVerified) {
        this.isVerified = isVerified;
        return this;
    }

    public GitHubEnterpriseOwnerInfoDomainsFilterBuilder orderBy(final GitHubVerifiableDomainOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseOwnerInfoDomainsFilter build() {
        return new GitHubEnterpriseOwnerInfoDomainsFilter(isApproved, isVerified, orderBy);
    }
}
