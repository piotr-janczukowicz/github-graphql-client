package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveEnterpriseSupportEntitlementInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String login;

    private GitHubRemoveEnterpriseSupportEntitlementInputBuilder() {}

    public static GitHubRemoveEnterpriseSupportEntitlementInputBuilder builder() {
        return new GitHubRemoveEnterpriseSupportEntitlementInputBuilder();
    }

    public static GitHubRemoveEnterpriseSupportEntitlementInputBuilder builder(final GitHubRemoveEnterpriseSupportEntitlementInput from) {
        return new GitHubRemoveEnterpriseSupportEntitlementInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .login(from.login());
    }

    public GitHubRemoveEnterpriseSupportEntitlementInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveEnterpriseSupportEntitlementInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubRemoveEnterpriseSupportEntitlementInputBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRemoveEnterpriseSupportEntitlementInput build() {
        return new GitHubRemoveEnterpriseSupportEntitlementInput(clientMutationId, enterpriseId, login);
    }
}
