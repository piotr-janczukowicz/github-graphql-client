package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder {

    private GitHubSecurityAdvisoryEcosystem ecosystem;
    private GitHubSecurityVulnerabilityOrder orderBy;
    private String packageValue;
    private List<GitHubSecurityAdvisorySeverity> severities;

    private GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder() {}

    public static GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder builder() {
        return new GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder();
    }

    public static GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder builder(final GitHubOrganizationInnersourceVulnerabilitiesFilter from) {
        return new GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder()
                .ecosystem(from.ecosystem())
                .orderBy(from.orderBy())
                .packageValue(from.packageValue())
                .severities(from.severities());
    }

    public GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder ecosystem(final GitHubSecurityAdvisoryEcosystem ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder orderBy(final GitHubSecurityVulnerabilityOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder packageValue(final String packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubOrganizationInnersourceVulnerabilitiesFilterBuilder severities(final List<GitHubSecurityAdvisorySeverity> severities) {
        this.severities = severities;
        return this;
    }

    public GitHubOrganizationInnersourceVulnerabilitiesFilter build() {
        return new GitHubOrganizationInnersourceVulnerabilitiesFilter(ecosystem, orderBy, packageValue, severities);
    }
}
