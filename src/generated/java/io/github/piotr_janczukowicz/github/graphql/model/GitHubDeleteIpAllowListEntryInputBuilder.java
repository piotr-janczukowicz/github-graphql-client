package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteIpAllowListEntryInputBuilder {

    private String clientMutationId;
    private String ipAllowListEntryId;

    private GitHubDeleteIpAllowListEntryInputBuilder() {}

    public static GitHubDeleteIpAllowListEntryInputBuilder builder() {
        return new GitHubDeleteIpAllowListEntryInputBuilder();
    }

    public static GitHubDeleteIpAllowListEntryInputBuilder builder(final GitHubDeleteIpAllowListEntryInput from) {
        return new GitHubDeleteIpAllowListEntryInputBuilder()
                .clientMutationId(from.clientMutationId())
                .ipAllowListEntryId(from.ipAllowListEntryId());
    }

    public GitHubDeleteIpAllowListEntryInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeleteIpAllowListEntryInputBuilder ipAllowListEntryId(final String ipAllowListEntryId) {
        this.ipAllowListEntryId = ipAllowListEntryId;
        return this;
    }

    public GitHubDeleteIpAllowListEntryInput build() {
        return new GitHubDeleteIpAllowListEntryInput(clientMutationId, ipAllowListEntryId);
    }
}
