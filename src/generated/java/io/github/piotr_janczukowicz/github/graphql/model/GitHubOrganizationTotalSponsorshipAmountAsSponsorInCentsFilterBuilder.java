package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder {

    private Instant since;
    private List<String> sponsorableLogins;
    private Instant until;

    private GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder() {}

    public static GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder builder() {
        return new GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder();
    }

    public static GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder builder(final GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilter from) {
        return new GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder()
                .since(from.since())
                .sponsorableLogins(from.sponsorableLogins())
                .until(from.until());
    }

    public GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder sponsorableLogins(final List<String> sponsorableLogins) {
        this.sponsorableLogins = sponsorableLogins;
        return this;
    }

    public GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilterBuilder until(final Instant until) {
        this.until = until;
        return this;
    }

    public GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilter build() {
        return new GitHubOrganizationTotalSponsorshipAmountAsSponsorInCentsFilter(since, sponsorableLogins, until);
    }
}
