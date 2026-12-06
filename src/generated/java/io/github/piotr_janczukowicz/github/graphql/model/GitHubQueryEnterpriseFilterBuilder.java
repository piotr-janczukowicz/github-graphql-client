package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubQueryEnterpriseFilterBuilder {

    private String invitationToken;

    private GitHubQueryEnterpriseFilterBuilder() {}

    public static GitHubQueryEnterpriseFilterBuilder builder() {
        return new GitHubQueryEnterpriseFilterBuilder();
    }

    public static GitHubQueryEnterpriseFilterBuilder builder(final GitHubQueryEnterpriseFilter from) {
        return new GitHubQueryEnterpriseFilterBuilder()
                .invitationToken(from.invitationToken());
    }

    public GitHubQueryEnterpriseFilterBuilder invitationToken(final String invitationToken) {
        this.invitationToken = invitationToken;
        return this;
    }

    public GitHubQueryEnterpriseFilter build() {
        return new GitHubQueryEnterpriseFilter(invitationToken);
    }
}
