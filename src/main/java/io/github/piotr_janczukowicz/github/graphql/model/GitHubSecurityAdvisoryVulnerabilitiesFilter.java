package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubSecurityAdvisoryVulnerabilitiesFilter(
        @Nullable List<GitHubSecurityAdvisoryClassification> classifications,
        @Nullable GitHubSecurityAdvisoryEcosystem ecosystem,
        @Nullable GitHubSecurityVulnerabilityOrder orderBy,
        @Nullable String packageValue,
        @Nullable List<GitHubSecurityAdvisorySeverity> severities) {
    public GitHubSecurityAdvisoryVulnerabilitiesFilter {
        classifications = ListUtils.copy(classifications);
        severities = ListUtils.copy(severities);
    }
}
