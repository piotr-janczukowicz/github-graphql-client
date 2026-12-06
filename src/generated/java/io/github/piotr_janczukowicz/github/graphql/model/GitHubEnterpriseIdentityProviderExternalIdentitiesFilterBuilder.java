package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder {

    private String login;
    private Boolean membersOnly;
    private String userName;

    private GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder() {}

    public static GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder builder() {
        return new GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder();
    }

    public static GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder builder(final GitHubEnterpriseIdentityProviderExternalIdentitiesFilter from) {
        return new GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder()
                .login(from.login())
                .membersOnly(from.membersOnly())
                .userName(from.userName());
    }

    public GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder membersOnly(final Boolean membersOnly) {
        this.membersOnly = membersOnly;
        return this;
    }

    public GitHubEnterpriseIdentityProviderExternalIdentitiesFilterBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubEnterpriseIdentityProviderExternalIdentitiesFilter build() {
        return new GitHubEnterpriseIdentityProviderExternalIdentitiesFilter(login, membersOnly, userName);
    }
}
