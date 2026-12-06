package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubUserContributionsCollectionFilterBuilder {

    private Instant from;
    private String organizationID;
    private Instant to;

    private GitHubUserContributionsCollectionFilterBuilder() {}

    public static GitHubUserContributionsCollectionFilterBuilder builder() {
        return new GitHubUserContributionsCollectionFilterBuilder();
    }

    public static GitHubUserContributionsCollectionFilterBuilder builder(final GitHubUserContributionsCollectionFilter source) {
        return new GitHubUserContributionsCollectionFilterBuilder()
                .from(source.from())
                .organizationID(source.organizationID())
                .to(source.to());
    }

    public GitHubUserContributionsCollectionFilterBuilder from(final Instant from) {
        this.from = from;
        return this;
    }

    public GitHubUserContributionsCollectionFilterBuilder organizationID(final String organizationID) {
        this.organizationID = organizationID;
        return this;
    }

    public GitHubUserContributionsCollectionFilterBuilder to(final Instant to) {
        this.to = to;
        return this;
    }

    public GitHubUserContributionsCollectionFilter build() {
        return new GitHubUserContributionsCollectionFilter(from, organizationID, to);
    }
}
