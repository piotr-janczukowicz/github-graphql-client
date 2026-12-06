package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder {

    private Instant since;
    private List<String> sponsorableLogins;
    private Instant until;

    private GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder() {}

    public static GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder builder() {
        return new GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder();
    }

    public static GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder builder(final GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter from) {
        return new GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder()
                .since(from.since())
                .sponsorableLogins(from.sponsorableLogins())
                .until(from.until());
    }

    public GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder since(final Instant since) {
        this.since = since;
        return this;
    }

    public GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder sponsorableLogins(final List<String> sponsorableLogins) {
        this.sponsorableLogins = sponsorableLogins;
        return this;
    }

    public GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilterBuilder until(final Instant until) {
        this.until = until;
        return this;
    }

    public GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter build() {
        return new GitHubSponsorableTotalSponsorshipAmountAsSponsorInCentsFilter(since, sponsorableLogins, until);
    }
}
