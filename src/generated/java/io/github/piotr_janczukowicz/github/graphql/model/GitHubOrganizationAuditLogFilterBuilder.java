package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationAuditLogFilterBuilder {

    private GitHubAuditLogOrder orderBy;
    private String query;

    private GitHubOrganizationAuditLogFilterBuilder() {}

    public static GitHubOrganizationAuditLogFilterBuilder builder() {
        return new GitHubOrganizationAuditLogFilterBuilder();
    }

    public static GitHubOrganizationAuditLogFilterBuilder builder(final GitHubOrganizationAuditLogFilter from) {
        return new GitHubOrganizationAuditLogFilterBuilder()
                .orderBy(from.orderBy())
                .query(from.query());
    }

    public GitHubOrganizationAuditLogFilterBuilder orderBy(final GitHubAuditLogOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationAuditLogFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitHubOrganizationAuditLogFilter build() {
        return new GitHubOrganizationAuditLogFilter(orderBy, query);
    }
}
