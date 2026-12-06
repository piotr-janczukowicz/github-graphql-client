package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder {

    private String login;
    private Boolean membersOnly;
    private String userName;

    private GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder() {}

    public static GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder builder() {
        return new GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder();
    }

    public static GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder builder(final GitHubOrganizationIdentityProviderExternalIdentitiesFilter from) {
        return new GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder()
                .login(from.login())
                .membersOnly(from.membersOnly())
                .userName(from.userName());
    }

    public GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder membersOnly(final Boolean membersOnly) {
        this.membersOnly = membersOnly;
        return this;
    }

    public GitHubOrganizationIdentityProviderExternalIdentitiesFilterBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubOrganizationIdentityProviderExternalIdentitiesFilter build() {
        return new GitHubOrganizationIdentityProviderExternalIdentitiesFilter(login, membersOnly, userName);
    }
}
