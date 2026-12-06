package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddEnterpriseSupportEntitlementInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String login;

    private GitHubAddEnterpriseSupportEntitlementInputBuilder() {}

    public static GitHubAddEnterpriseSupportEntitlementInputBuilder builder() {
        return new GitHubAddEnterpriseSupportEntitlementInputBuilder();
    }

    public static GitHubAddEnterpriseSupportEntitlementInputBuilder builder(final GitHubAddEnterpriseSupportEntitlementInput from) {
        return new GitHubAddEnterpriseSupportEntitlementInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .login(from.login());
    }

    public GitHubAddEnterpriseSupportEntitlementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubAddEnterpriseSupportEntitlementInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubAddEnterpriseSupportEntitlementInputBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubAddEnterpriseSupportEntitlementInput build() {
        return new GitHubAddEnterpriseSupportEntitlementInput(clientMutationId, enterpriseId, login);
    }
}
