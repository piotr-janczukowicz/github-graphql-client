package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveEnterpriseAdminInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private String login;

    private GitHubRemoveEnterpriseAdminInputBuilder() {}

    public static GitHubRemoveEnterpriseAdminInputBuilder builder() {
        return new GitHubRemoveEnterpriseAdminInputBuilder();
    }

    public static GitHubRemoveEnterpriseAdminInputBuilder builder(final GitHubRemoveEnterpriseAdminInput from) {
        return new GitHubRemoveEnterpriseAdminInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .login(from.login());
    }

    public GitHubRemoveEnterpriseAdminInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubRemoveEnterpriseAdminInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubRemoveEnterpriseAdminInputBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRemoveEnterpriseAdminInput build() {
        return new GitHubRemoveEnterpriseAdminInput(clientMutationId, enterpriseId, login);
    }
}
