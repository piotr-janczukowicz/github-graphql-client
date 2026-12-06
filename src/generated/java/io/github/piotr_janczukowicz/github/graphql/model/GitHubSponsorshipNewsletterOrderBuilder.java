package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorshipNewsletterOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSponsorshipNewsletterOrderField field;

    private GitHubSponsorshipNewsletterOrderBuilder() {}

    public static GitHubSponsorshipNewsletterOrderBuilder builder() {
        return new GitHubSponsorshipNewsletterOrderBuilder();
    }

    public static GitHubSponsorshipNewsletterOrderBuilder builder(final GitHubSponsorshipNewsletterOrder from) {
        return new GitHubSponsorshipNewsletterOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSponsorshipNewsletterOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSponsorshipNewsletterOrderBuilder field(final GitHubSponsorshipNewsletterOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSponsorshipNewsletterOrder build() {
        return new GitHubSponsorshipNewsletterOrder(direction, field);
    }
}
