package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder {

    private List<GitHubSecurityAdvisoryClassification> classifications;
    private GitHubSecurityAdvisoryEcosystem ecosystem;
    private GitHubSecurityVulnerabilityOrder orderBy;
    private String packageValue;
    private List<GitHubSecurityAdvisorySeverity> severities;

    private GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder() {}

    public static GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder builder() {
        return new GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder();
    }

    public static GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder builder(final GitHubSecurityAdvisoryVulnerabilitiesFilter from) {
        return new GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder()
                .classifications(from.classifications())
                .ecosystem(from.ecosystem())
                .orderBy(from.orderBy())
                .packageValue(from.packageValue())
                .severities(from.severities());
    }

    public GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder classifications(final List<GitHubSecurityAdvisoryClassification> classifications) {
        this.classifications = classifications;
        return this;
    }

    public GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder ecosystem(final GitHubSecurityAdvisoryEcosystem ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder orderBy(final GitHubSecurityVulnerabilityOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder packageValue(final String packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder severities(final List<GitHubSecurityAdvisorySeverity> severities) {
        this.severities = severities;
        return this;
    }

    public GitHubSecurityAdvisoryVulnerabilitiesFilter build() {
        return new GitHubSecurityAdvisoryVulnerabilitiesFilter(classifications, ecosystem, orderBy, packageValue, severities);
    }
}
