package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubQuerySecurityVulnerabilitiesFilterBuilder {

    private List<GitHubSecurityAdvisoryClassification> classifications;
    private GitHubSecurityAdvisoryEcosystem ecosystem;
    private GitHubSecurityVulnerabilityOrder orderBy;
    private String packageValue;
    private List<GitHubSecurityAdvisorySeverity> severities;

    private GitHubQuerySecurityVulnerabilitiesFilterBuilder() {}

    public static GitHubQuerySecurityVulnerabilitiesFilterBuilder builder() {
        return new GitHubQuerySecurityVulnerabilitiesFilterBuilder();
    }

    public static GitHubQuerySecurityVulnerabilitiesFilterBuilder builder(final GitHubQuerySecurityVulnerabilitiesFilter from) {
        return new GitHubQuerySecurityVulnerabilitiesFilterBuilder()
                .classifications(from.classifications())
                .ecosystem(from.ecosystem())
                .orderBy(from.orderBy())
                .packageValue(from.packageValue())
                .severities(from.severities());
    }

    public GitHubQuerySecurityVulnerabilitiesFilterBuilder classifications(final List<GitHubSecurityAdvisoryClassification> classifications) {
        this.classifications = classifications;
        return this;
    }

    public GitHubQuerySecurityVulnerabilitiesFilterBuilder ecosystem(final GitHubSecurityAdvisoryEcosystem ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubQuerySecurityVulnerabilitiesFilterBuilder orderBy(final GitHubSecurityVulnerabilityOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubQuerySecurityVulnerabilitiesFilterBuilder packageValue(final String packageValue) {
        this.packageValue = packageValue;
        return this;
    }

    public GitHubQuerySecurityVulnerabilitiesFilterBuilder severities(final List<GitHubSecurityAdvisorySeverity> severities) {
        this.severities = severities;
        return this;
    }

    public GitHubQuerySecurityVulnerabilitiesFilter build() {
        return new GitHubQuerySecurityVulnerabilitiesFilter(classifications, ecosystem, orderBy, packageValue, severities);
    }
}
