package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

public record GitHubQuerySecurityAdvisoriesFilter(
        @Nullable List<GitHubSecurityAdvisoryClassification> classifications,
        @Nullable Double epssPercentage,
        @Nullable Double epssPercentile,
        @Nullable GitHubSecurityAdvisoryIdentifierFilter identifier,
        @Nullable Boolean isWithdrawn,
        @Nullable GitHubSecurityAdvisoryOrder orderBy,
        @Nullable Instant publishedSince,
        @Nullable List<GitHubSecurityAdvisorySeverity> severities,
        @Nullable Instant updatedSince) {
    public GitHubQuerySecurityAdvisoriesFilter {
        classifications = ListUtils.copy(classifications);
        severities = ListUtils.copy(severities);
    }
}
