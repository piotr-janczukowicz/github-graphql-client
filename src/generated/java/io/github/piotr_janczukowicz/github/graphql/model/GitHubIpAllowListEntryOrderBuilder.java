package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIpAllowListEntryOrderBuilder {

    private GitHubOrderDirection direction;
    private GitHubIpAllowListEntryOrderField field;

    private GitHubIpAllowListEntryOrderBuilder() {}

    public static GitHubIpAllowListEntryOrderBuilder builder() {
        return new GitHubIpAllowListEntryOrderBuilder();
    }

    public static GitHubIpAllowListEntryOrderBuilder builder(final GitHubIpAllowListEntryOrder from) {
        return new GitHubIpAllowListEntryOrderBuilder()
                .direction(from.direction())
                .field(from.field());
    }

    public GitHubIpAllowListEntryOrderBuilder direction(final GitHubOrderDirection direction) {
        this.direction = direction;
        return this;
    }

    public GitHubIpAllowListEntryOrderBuilder field(final GitHubIpAllowListEntryOrderField field) {
        this.field = field;
        return this;
    }

    public GitHubIpAllowListEntryOrder build() {
        return new GitHubIpAllowListEntryOrder(direction, field);
    }
}
