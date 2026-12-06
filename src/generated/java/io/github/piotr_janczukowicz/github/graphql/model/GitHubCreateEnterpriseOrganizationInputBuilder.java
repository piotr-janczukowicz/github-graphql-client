package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateEnterpriseOrganizationInputBuilder {

    private List<String> adminLogins;
    private String billingEmail;
    private String clientMutationId;
    private String enterpriseId;
    private String login;
    private String profileName;

    private GitHubCreateEnterpriseOrganizationInputBuilder() {}

    public static GitHubCreateEnterpriseOrganizationInputBuilder builder() {
        return new GitHubCreateEnterpriseOrganizationInputBuilder();
    }

    public static GitHubCreateEnterpriseOrganizationInputBuilder builder(final GitHubCreateEnterpriseOrganizationInput from) {
        return new GitHubCreateEnterpriseOrganizationInputBuilder()
                .adminLogins(from.adminLogins())
                .billingEmail(from.billingEmail())
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .login(from.login())
                .profileName(from.profileName());
    }

    public GitHubCreateEnterpriseOrganizationInputBuilder adminLogins(final List<String> adminLogins) {
        this.adminLogins = adminLogins;
        return this;
    }

    public GitHubCreateEnterpriseOrganizationInputBuilder billingEmail(final String billingEmail) {
        this.billingEmail = billingEmail;
        return this;
    }

    public GitHubCreateEnterpriseOrganizationInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubCreateEnterpriseOrganizationInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubCreateEnterpriseOrganizationInputBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubCreateEnterpriseOrganizationInputBuilder profileName(final String profileName) {
        this.profileName = profileName;
        return this;
    }

    public GitHubCreateEnterpriseOrganizationInput build() {
        return new GitHubCreateEnterpriseOrganizationInput(adminLogins, billingEmail, clientMutationId, enterpriseId, login, profileName);
    }
}
