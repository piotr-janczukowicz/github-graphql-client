package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSponsorsActivityOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubSponsorsActivityOrderField field;

    private GitHubSponsorsActivityOrderBuilder() {}

    public static GitHubSponsorsActivityOrderBuilder builder() {
        return new GitHubSponsorsActivityOrderBuilder();
    }

    public static GitHubSponsorsActivityOrderBuilder builder(final GitHubSponsorsActivityOrder from) {
        return new GitHubSponsorsActivityOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubSponsorsActivityOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubSponsorsActivityOrderBuilder field(final GitHubSponsorsActivityOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubSponsorsActivityOrder build() {
        return new GitHubSponsorsActivityOrder(direction, field);
    }
}
