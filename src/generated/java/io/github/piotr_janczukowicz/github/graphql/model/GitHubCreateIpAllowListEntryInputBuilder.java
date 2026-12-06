package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateIpAllowListEntryInputBuilder {

    private String allowListValue;
    private String clientMutationId;
    private Boolean isActive;
    private String name;
    private String ownerId;

    private GitHubCreateIpAllowListEntryInputBuilder() {}

    public static GitHubCreateIpAllowListEntryInputBuilder builder() {
        return new GitHubCreateIpAllowListEntryInputBuilder();
    }

    public static GitHubCreateIpAllowListEntryInputBuilder builder(final GitHubCreateIpAllowListEntryInput from) {
        return new GitHubCreateIpAllowListEntryInputBuilder()
                .allowListValue(from.allowListValue())
                .clientMutationId(from.clientMutationId())
                .isActive(from.isActive())
                .name(from.name())
                .ownerId(from.ownerId());
    }

    public GitHubCreateIpAllowListEntryInputBuilder allowListValue(final String allowListValue) {
        this.allowListValue = allowListValue;
        return this;
    }

    public GitHubCreateIpAllowListEntryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateIpAllowListEntryInputBuilder isActive(final Boolean isActive) {
        this.isActive = isActive;
        return this;
    }

    public GitHubCreateIpAllowListEntryInputBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateIpAllowListEntryInputBuilder ownerId(final String ownerId) {
        this.ownerId = ownerId;
        return this;
    }

    public GitHubCreateIpAllowListEntryInput build() {
        return new GitHubCreateIpAllowListEntryInput(allowListValue, clientMutationId, isActive, name, ownerId);
    }
}
