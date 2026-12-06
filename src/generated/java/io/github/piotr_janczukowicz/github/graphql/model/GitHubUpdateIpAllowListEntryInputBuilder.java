package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateIpAllowListEntryInputBuilder {

    private String allowListValue;
    private String clientMutationId;
    private String ipAllowListEntryId;
    private Boolean isActive;
    private String name;

    private GitHubUpdateIpAllowListEntryInputBuilder() {}

    public static GitHubUpdateIpAllowListEntryInputBuilder builder() {
        return new GitHubUpdateIpAllowListEntryInputBuilder();
    }

    public static GitHubUpdateIpAllowListEntryInputBuilder builder(final GitHubUpdateIpAllowListEntryInput from) {
        return new GitHubUpdateIpAllowListEntryInputBuilder()
                .allowListValue(from.allowListValue())
                .clientMutationId(from.clientMutationId())
                .ipAllowListEntryId(from.ipAllowListEntryId())
                .isActive(from.isActive())
                .name(from.name());
    }

    public GitHubUpdateIpAllowListEntryInputBuilder allowListValue(final String allowListValue) {
        this.allowListValue = allowListValue;
        return this;
    }

    public GitHubUpdateIpAllowListEntryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateIpAllowListEntryInputBuilder ipAllowListEntryId(final String ipAllowListEntryId) {
        this.ipAllowListEntryId = ipAllowListEntryId;
        return this;
    }

    public GitHubUpdateIpAllowListEntryInputBuilder isActive(final Boolean isActive) {
        this.isActive = isActive;
        return this;
    }

    public GitHubUpdateIpAllowListEntryInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateIpAllowListEntryInput build() {
        return new GitHubUpdateIpAllowListEntryInput(allowListValue, clientMutationId, ipAllowListEntryId, isActive, name);
    }
}
