package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubEnterpriseInnersourceVulnerabilitiesFilter(
        @Nullable GitHubSecurityAdvisoryEcosystem ecosystem,
        @Nullable GitHubSecurityVulnerabilityOrder orderBy,
        @Nullable String packageValue,
        @Nullable List<GitHubSecurityAdvisorySeverity> severities) {
    public GitHubEnterpriseInnersourceVulnerabilitiesFilter {
        severities = ListUtils.copy(severities);
    }
}
