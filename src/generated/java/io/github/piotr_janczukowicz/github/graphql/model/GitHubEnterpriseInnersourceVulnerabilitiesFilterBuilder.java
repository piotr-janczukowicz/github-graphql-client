package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder {

    private GitHubSecurityAdvisoryEcosystem ecosystem;
    private GitHubSecurityVulnerabilityOrder orderBy;
    private String packageValue;
    private List<GitHubSecurityAdvisorySeverity> severities;

    private GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder() {}

    public static GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder builder() {
        return new GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder();
    }

    public static GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder builder(final GitHubEnterpriseInnersourceVulnerabilitiesFilter from) {
        return new GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder()
                .ecosystem(from.ecosystem())
                .orderBy(from.orderBy())
                .packageValue(from.packageValue())
                .severities(from.severities());
    }

    public GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder ecosystem(final GitHubSecurityAdvisoryEcosystem ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder orderBy(final GitHubSecurityVulnerabilityOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder packageValue(final String packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubEnterpriseInnersourceVulnerabilitiesFilterBuilder severities(final List<GitHubSecurityAdvisorySeverity> severities) {
        this.severities = severities;
        return this;
    }

    public GitHubEnterpriseInnersourceVulnerabilitiesFilter build() {
        return new GitHubEnterpriseInnersourceVulnerabilitiesFilter(ecosystem, orderBy, packageValue, severities);
    }
}
