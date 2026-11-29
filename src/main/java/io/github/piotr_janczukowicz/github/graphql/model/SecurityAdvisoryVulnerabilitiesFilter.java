package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@RecordBuilder
public record SecurityAdvisoryVulnerabilitiesFilter(
        @Nullable List<SecurityAdvisoryClassification> classifications,
        @Nullable SecurityAdvisoryEcosystem ecosystem,
        @Nullable SecurityVulnerabilityOrder orderBy,
        @Nullable String packageValue,
        @Nullable List<SecurityAdvisorySeverity> severities) {
    public SecurityAdvisoryVulnerabilitiesFilter {
        classifications = ListUtils.copy(classifications);
        severities = ListUtils.copy(severities);
    }
}
