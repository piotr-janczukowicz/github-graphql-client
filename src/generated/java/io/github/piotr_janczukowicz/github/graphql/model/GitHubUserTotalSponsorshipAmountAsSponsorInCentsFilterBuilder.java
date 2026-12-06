package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder {

    private Instant since;
    private List<String> sponsorableLogins;
    private Instant until;

    private GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder() {}

    public static GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder builder() {
        return new GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder();
    }

    public static GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder builder(final GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilter from) {
        return new GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder()
                .since(from.since())
                .sponsorableLogins(from.sponsorableLogins())
                .until(from.until());
    }

    public GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder sponsorableLogins(final List<String> sponsorableLogins) {
        this.sponsorableLogins = sponsorableLogins;
        return this;
    }

    public GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilterBuilder until(final Instant until) {
        this.until = until;
        return this;
    }

    public GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilter build() {
        return new GitHubUserTotalSponsorshipAmountAsSponsorInCentsFilter(since, sponsorableLogins, until);
    }
}
