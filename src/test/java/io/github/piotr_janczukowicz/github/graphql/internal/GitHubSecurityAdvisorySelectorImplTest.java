package io.github.piotr_janczukowicz.github.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCvssSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCweSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEpssSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubOrderDirection;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryIdentifierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryReferenceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrderBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrderField;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilitySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitHubSecurityAdvisorySelectorImplTest {

    private static final String VALUE_2024_05_01_T10_15_30_Z = "2024-05-01T10:15:30Z";

    private static final String RESPONSE = "{" + "\"classification\":\"GENERAL\"" + "," + "\"cveId\":\"x\"" + ","
            + "\"cvss\":{\"score\": 1.5}" + "," + "\"cvssSeverities\":{\"cvssV3\": {\"score\": 1.5}}" + ","
            + "\"cwes\":{\"nodes\": [{\"cweId\": \"x\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"databaseId\":1" + "," + "\"description\":\"x\"" + "," + "\"epss\":{\"percentage\": 1.5}" + ","
            + "\"ghsaId\":\"x\"" + "," + "\"githubReviewedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"id\":\"x\"" + ","
            + "\"identifiers\":[{\"type\": \"x\"}]" + "," + "\"notificationsPermalink\":\"x\"" + ","
            + "\"nvdPublishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"origin\":\"x\"" + "," + "\"permalink\":\"x\""
            + "," + "\"publishedAt\":\"2024-05-01T10:15:30Z\"" + "," + "\"references\":[{\"url\": \"x\"}]" + ","
            + "\"repositoryAdvisoryUrl\":\"x\"" + "," + "\"severity\":\"CRITICAL\"" + ","
            + "\"sourceCodeLocation\":\"x\"" + "," + "\"summary\":\"x\"" + ","
            + "\"updatedAt\":\"2024-05-01T10:15:30Z\"" + ","
            + "\"vulnerabilities\":{\"nodes\": [{\"severity\": \"CRITICAL\"}], \"pageInfo\": {\"hasNextPage\": false, \"endCursor\": null}}"
            + "," + "\"withdrawnAt\":\"2024-05-01T10:15:30Z\"" + "}";

    private static List<Object> readWithArguments(final GitHubSecurityAdvisorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.classification());
        values.add(selector.cveId());
        values.add(selector.cvss(GitHubCvssSelector::score));
        values.add(selector.cvssSeverities(child -> child.cvssV3(GitHubCvssSelector::score)));
        values.add(selector.cwes(Paging.first(1), GitHubCweSelector::cweId));
        values.add(selector.databaseId());
        values.add(selector.description());
        values.add(selector.epss(GitHubEpssSelector::percentage));
        values.add(selector.ghsaId());
        values.add(selector.githubReviewedAt());
        values.add(selector.id());
        values.add(selector.identifiers(GitHubSecurityAdvisoryIdentifierSelector::type));
        values.add(selector.notificationsPermalink());
        values.add(selector.nvdPublishedAt());
        values.add(selector.origin());
        values.add(selector.permalink());
        values.add(selector.publishedAt());
        values.add(selector.references(GitHubSecurityAdvisoryReferenceSelector::url));
        values.add(selector.repositoryAdvisoryUrl());
        values.add(selector.severity());
        values.add(selector.sourceCodeLocation());
        values.add(selector.summary());
        values.add(selector.updatedAt());
        values.add(selector.vulnerabilities(
                Paging.first(1),
                GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder.builder()
                        .classifications(List.of(GitHubSecurityAdvisoryClassification.GENERAL))
                        .ecosystem(GitHubSecurityAdvisoryEcosystem.ACTIONS)
                        .orderBy(GitHubSecurityVulnerabilityOrderBuilder.builder()
                                .direction(GitHubOrderDirection.ASC)
                                .field(GitHubSecurityVulnerabilityOrderField.UPDATED_AT)
                                .build())
                        .packageValue("x")
                        .severities(List.of(GitHubSecurityAdvisorySeverity.CRITICAL))
                        .build(),
                GitHubSecurityVulnerabilitySelector::severity));
        values.add(selector.withdrawnAt());
        return values;
    }

    private static List<Object> readWithoutArguments(final GitHubSecurityAdvisorySelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.vulnerabilities(Paging.first(1), GitHubSecurityVulnerabilitySelector::severity));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitHubSecurityAdvisorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSecurityAdvisorySelectorImpl::new,
                GitHubSecurityAdvisorySelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        GitHubSecurityAdvisoryClassification.GENERAL,
                        "x",
                        1.5,
                        1.5,
                        new Connection<>(List.of("x"), false, null),
                        1,
                        "x",
                        1.5,
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        List.of("x"),
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        List.of("x"),
                        "x",
                        GitHubSecurityAdvisorySeverity.CRITICAL,
                        "x",
                        "x",
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z),
                        new Connection<>(List.of(GitHubSecurityAdvisorySeverity.CRITICAL), false, null),
                        Instant.parse(VALUE_2024_05_01_T10_15_30_Z));
    }

    @Test
    void read_shouldMapTheShortForms_whenTheResponseHasAllValues() {
        final GitHubSecurityAdvisorySelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitHubSecurityAdvisorySelectorImpl::new,
                GitHubSecurityAdvisorySelectorImplTest::readWithoutArguments);

        final List<Object> values = readWithoutArguments(selector);

        assertThat(values)
                .containsExactly(new Connection<>(List.of(GitHubSecurityAdvisorySeverity.CRITICAL), false, null));
    }
}
