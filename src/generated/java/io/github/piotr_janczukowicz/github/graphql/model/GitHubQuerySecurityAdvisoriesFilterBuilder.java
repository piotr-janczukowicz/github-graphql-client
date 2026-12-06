package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubQuerySecurityAdvisoriesFilterBuilder {

    private List<GitHubSecurityAdvisoryClassification> classifications;
    private Double epssPercentage;
    private Double epssPercentile;
    private GitHubSecurityAdvisoryIdentifierFilter identifier;
    private Boolean isWithdrawn;
    private GitHubSecurityAdvisoryOrder orderBy;
    private Instant publishedSince;
    private List<GitHubSecurityAdvisorySeverity> severities;
    private Instant updatedSince;

    private GitHubQuerySecurityAdvisoriesFilterBuilder() {}

    public static GitHubQuerySecurityAdvisoriesFilterBuilder builder() {
        return new GitHubQuerySecurityAdvisoriesFilterBuilder();
    }

    public static GitHubQuerySecurityAdvisoriesFilterBuilder builder(final GitHubQuerySecurityAdvisoriesFilter from) {
        return new GitHubQuerySecurityAdvisoriesFilterBuilder()
                .classifications(from.classifications())
                .epssPercentage(from.epssPercentage())
                .epssPercentile(from.epssPercentile())
                .identifier(from.identifier())
                .isWithdrawn(from.isWithdrawn())
                .orderBy(from.orderBy())
                .publishedSince(from.publishedSince())
                .severities(from.severities())
                .updatedSince(from.updatedSince());
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder classifications(final List<GitHubSecurityAdvisoryClassification> classifications) {
        this.classifications = classifications;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder epssPercentage(final Double epssPercentage) {
        this.epssPercentage = epssPercentage;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder epssPercentile(final Double epssPercentile) {
        this.epssPercentile = epssPercentile;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder identifier(final GitHubSecurityAdvisoryIdentifierFilter identifier) {
        this.identifier = identifier;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder isWithdrawn(final Boolean isWithdrawn) {
        this.isWithdrawn = isWithdrawn;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder orderBy(final GitHubSecurityAdvisoryOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder publishedSince(final Instant publishedSince) {
        this.publishedSince = publishedSince;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder severities(final List<GitHubSecurityAdvisorySeverity> severities) {
        this.severities = severities;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilterBuilder updatedSince(final Instant updatedSince) {
        this.updatedSince = updatedSince;
        return this;
    }

    public GitHubQuerySecurityAdvisoriesFilter build() {
        return new GitHubQuerySecurityAdvisoriesFilter(classifications, epssPercentage, epssPercentile, identifier, isWithdrawn, orderBy, publishedSince, severities, updatedSince);
    }
}
