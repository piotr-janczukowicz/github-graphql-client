package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

public interface GitHubSecurityAdvisorySelector {

    GitHubSecurityAdvisoryClassification classification();

    @Nullable String cveId();

    /** @deprecated Deprecated in the API description. */
    @Deprecated
    <R extends @Nullable Object> R cvss(Function<GitHubCvssSelector, R> selection);

    <R extends @Nullable Object> R cvssSeverities(Function<GitHubCvssSeveritiesSelector, R> selection);

    <R extends @Nullable Object> Connection<R> cwes(Paging paging, Function<GitHubCweSelector, R> selection);

    @Nullable Integer databaseId();

    String description();

    <R extends @Nullable Object> @Nullable R epss(Function<GitHubEpssSelector, R> selection);

    String ghsaId();

    @Nullable Instant githubReviewedAt();

    String id();

    <R extends @Nullable Object> List<R> identifiers(Function<GitHubSecurityAdvisoryIdentifierSelector, R> selection);

    @Nullable String notificationsPermalink();

    @Nullable Instant nvdPublishedAt();

    String origin();

    @Nullable String permalink();

    Instant publishedAt();

    <R extends @Nullable Object> List<R> references(Function<GitHubSecurityAdvisoryReferenceSelector, R> selection);

    @Nullable String repositoryAdvisoryUrl();

    GitHubSecurityAdvisorySeverity severity();

    @Nullable String sourceCodeLocation();

    String summary();

    Instant updatedAt();

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging,
            GitHubSecurityAdvisoryVulnerabilitiesFilter filter,
            Function<GitHubSecurityVulnerabilitySelector, R> selection);

    <R extends @Nullable Object> Connection<R> vulnerabilities(
            Paging paging, Function<GitHubSecurityVulnerabilitySelector, R> selection);

    @Nullable Instant withdrawnAt();
}
