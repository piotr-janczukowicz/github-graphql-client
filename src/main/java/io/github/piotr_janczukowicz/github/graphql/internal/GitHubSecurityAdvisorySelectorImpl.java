package io.github.piotr_janczukowicz.github.graphql.internal;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.graphql.model.GitHubCvssSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCvssSeveritiesSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubCweSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubEpssSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryClassification;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryEcosystem;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryIdentifierSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryReferenceSelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySelector;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisorySeverity;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryVulnerabilitiesFilter;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilityOrder;
import io.github.piotr_janczukowicz.github.graphql.model.GitHubSecurityVulnerabilitySelector;
import io.github.piotr_janczukowicz.graphql.Connection;
import io.github.piotr_janczukowicz.graphql.Paging;
import io.github.piotr_janczukowicz.graphql.internal.Argument;
import io.github.piotr_janczukowicz.graphql.internal.Cursor;
import io.github.piotr_janczukowicz.graphql.internal.LeafType;
import java.time.Instant;
import java.util.List;
import java.util.function.Function;
import org.jspecify.annotations.Nullable;

final class GitHubSecurityAdvisorySelectorImpl implements GitHubSecurityAdvisorySelector {

    private static final String TYPE_STRING = "String";

    private final Cursor cursor;

    GitHubSecurityAdvisorySelectorImpl(final Cursor cursor) {
        this.cursor = cursor;
    }

    @Override
    public GitHubSecurityAdvisoryClassification classification() {
        return cursor.requiredScalar(
                "classification",
                LeafType.ofEnum(
                        GitHubSecurityAdvisoryClassification::of, GitHubSecurityAdvisoryClassification.GENERAL));
    }

    @Override
    public @Nullable String cveId() {
        return cursor.scalar("cveId", LeafType.STRING);
    }

    @Deprecated
    @Override
    public <R extends @Nullable Object> R cvss(final Function<GitHubCvssSelector, R> selection) {
        return cursor.requiredObject("cvss", child -> selection.apply(new GitHubCvssSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> R cvssSeverities(final Function<GitHubCvssSeveritiesSelector, R> selection) {
        return cursor.requiredObject(
                "cvssSeverities", child -> selection.apply(new GitHubCvssSeveritiesSelectorImpl(child)));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> cwes(
            final Paging paging, final Function<GitHubCweSelector, R> selection) {
        requireNonNull(paging, "paging");
        return cursor.requiredPage(
                "cwes",
                child -> selection.apply(new GitHubCweSelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()));
    }

    @Override
    public @Nullable Integer databaseId() {
        return cursor.scalar("databaseId", LeafType.INT);
    }

    @Override
    public String description() {
        return cursor.requiredScalar("description", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> @Nullable R epss(final Function<GitHubEpssSelector, R> selection) {
        return cursor.object("epss", child -> selection.apply(new GitHubEpssSelectorImpl(child)));
    }

    @Override
    public String ghsaId() {
        return cursor.requiredScalar("ghsaId", LeafType.STRING);
    }

    @Override
    public @Nullable Instant githubReviewedAt() {
        return cursor.scalar("githubReviewedAt", LeafType.INSTANT);
    }

    @Override
    public String id() {
        return cursor.requiredScalar("id", LeafType.STRING);
    }

    @Override
    public <R extends @Nullable Object> List<R> identifiers(
            final Function<GitHubSecurityAdvisoryIdentifierSelector, R> selection) {
        return cursor.requiredList(
                "identifiers", child -> selection.apply(new GitHubSecurityAdvisoryIdentifierSelectorImpl(child)));
    }

    @Override
    public @Nullable String notificationsPermalink() {
        return cursor.scalar("notificationsPermalink", LeafType.STRING);
    }

    @Override
    public @Nullable Instant nvdPublishedAt() {
        return cursor.scalar("nvdPublishedAt", LeafType.INSTANT);
    }

    @Override
    public String origin() {
        return cursor.requiredScalar("origin", LeafType.STRING);
    }

    @Override
    public @Nullable String permalink() {
        return cursor.scalar("permalink", LeafType.STRING);
    }

    @Override
    public Instant publishedAt() {
        return cursor.requiredScalar("publishedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> List<R> references(
            final Function<GitHubSecurityAdvisoryReferenceSelector, R> selection) {
        return cursor.requiredList(
                "references", child -> selection.apply(new GitHubSecurityAdvisoryReferenceSelectorImpl(child)));
    }

    @Override
    public @Nullable String repositoryAdvisoryUrl() {
        return cursor.scalar("repositoryAdvisoryUrl", LeafType.STRING);
    }

    @Override
    public GitHubSecurityAdvisorySeverity severity() {
        return cursor.requiredScalar(
                "severity",
                LeafType.ofEnum(GitHubSecurityAdvisorySeverity::of, GitHubSecurityAdvisorySeverity.CRITICAL));
    }

    @Override
    public @Nullable String sourceCodeLocation() {
        return cursor.scalar("sourceCodeLocation", LeafType.STRING);
    }

    @Override
    public String summary() {
        return cursor.requiredScalar("summary", LeafType.STRING);
    }

    @Override
    public Instant updatedAt() {
        return cursor.requiredScalar("updatedAt", LeafType.INSTANT);
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilities(
            final Paging paging,
            final GitHubSecurityAdvisoryVulnerabilitiesFilter filter,
            final Function<GitHubSecurityVulnerabilitySelector, R> selection) {
        requireNonNull(paging, "paging");
        requireNonNull(filter, "filter");
        return cursor.requiredPage(
                "vulnerabilities",
                child -> selection.apply(new GitHubSecurityVulnerabilitySelectorImpl(child)),
                Argument.of("first", "Int!", paging.count()),
                Argument.of("after", TYPE_STRING, paging.cursor()),
                Argument.of(
                        "classifications",
                        "[SecurityAdvisoryClassification!]",
                        filter.classifications(),
                        GitHubSecurityAdvisoryClassification::value),
                Argument.of(
                        "ecosystem",
                        "SecurityAdvisoryEcosystem",
                        filter.ecosystem(),
                        GitHubSecurityAdvisoryEcosystem::value),
                Argument.of(
                        "orderBy",
                        "SecurityVulnerabilityOrder",
                        filter.orderBy(),
                        GitHubSecurityVulnerabilityOrder::toVariable),
                Argument.of("package", TYPE_STRING, filter.packageValue()),
                Argument.of(
                        "severities",
                        "[SecurityAdvisorySeverity!]",
                        filter.severities(),
                        GitHubSecurityAdvisorySeverity::value));
    }

    @Override
    public <R extends @Nullable Object> Connection<R> vulnerabilities(
            final Paging paging, final Function<GitHubSecurityVulnerabilitySelector, R> selection) {
        return vulnerabilities(
                paging,
                GitHubSecurityAdvisoryVulnerabilitiesFilterBuilder.builder().build(),
                selection);
    }

    @Override
    public @Nullable Instant withdrawnAt() {
        return cursor.scalar("withdrawnAt", LeafType.INSTANT);
    }
}
