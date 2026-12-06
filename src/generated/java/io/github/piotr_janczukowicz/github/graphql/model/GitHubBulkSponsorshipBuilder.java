package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBulkSponsorshipBuilder {

    private Integer amount;
    private String sponsorableId;
    private String sponsorableLogin;

    private GitHubBulkSponsorshipBuilder() {}

    public static GitHubBulkSponsorshipBuilder builder() {
        return new GitHubBulkSponsorshipBuilder();
    }

    public static GitHubBulkSponsorshipBuilder builder(final GitHubBulkSponsorship from) {
        return new GitHubBulkSponsorshipBuilder()
                .amount(from.amount())
                .sponsorableId(from.sponsorableId())
                .sponsorableLogin(from.sponsorableLogin());
    }

    public GitHubBulkSponsorshipBuilder amount(final Integer amount) {
        this.amount = amount;
        return this;
    }

    public GitHubBulkSponsorshipBuilder sponsorableId(final String sponsorableId) {
        this.sponsorableId = sponsorableId;
        return this;
    }

    public GitHubBulkSponsorshipBuilder sponsorableLogin(final String sponsorableLogin) {
        this.sponsorableLogin = sponsorableLogin;
        return this;
    }

    public GitHubBulkSponsorship build() {
        return new GitHubBulkSponsorship(amount, sponsorableId, sponsorableLogin);
    }
}
