package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOidcProviderExternalIdentitiesFilterBuilder {

    private String login;
    private Boolean membersOnly;
    private String userName;

    private GitHubOidcProviderExternalIdentitiesFilterBuilder() {}

    public static GitHubOidcProviderExternalIdentitiesFilterBuilder builder() {
        return new GitHubOidcProviderExternalIdentitiesFilterBuilder();
    }

    public static GitHubOidcProviderExternalIdentitiesFilterBuilder builder(final GitHubOidcProviderExternalIdentitiesFilter from) {
        return new GitHubOidcProviderExternalIdentitiesFilterBuilder()
                .login(from.login())
                .membersOnly(from.membersOnly())
                .userName(from.userName());
    }

    public GitHubOidcProviderExternalIdentitiesFilterBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubOidcProviderExternalIdentitiesFilterBuilder membersOnly(final Boolean membersOnly) {
        this.membersOnly = membersOnly;
        return this;
    }

    public GitHubOidcProviderExternalIdentitiesFilterBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubOidcProviderExternalIdentitiesFilter build() {
        return new GitHubOidcProviderExternalIdentitiesFilter(login, membersOnly, userName);
    }
}
