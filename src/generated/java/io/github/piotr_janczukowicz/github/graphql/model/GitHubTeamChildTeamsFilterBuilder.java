package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubTeamChildTeamsFilterBuilder {

    private Boolean immediateOnly;
    private GitHubTeamOrder orderBy;
    private List<String> userLogins;

    private GitHubTeamChildTeamsFilterBuilder() {}

    public static GitHubTeamChildTeamsFilterBuilder builder() {
        return new GitHubTeamChildTeamsFilterBuilder();
    }

    public static GitHubTeamChildTeamsFilterBuilder builder(final GitHubTeamChildTeamsFilter from) {
        return new GitHubTeamChildTeamsFilterBuilder()
                .immediateOnly(from.immediateOnly())
                .orderBy(from.orderBy())
                .userLogins(from.userLogins());
    }

    public GitHubTeamChildTeamsFilterBuilder immediateOnly(final Boolean immediateOnly) {
        this.immediateOnly = immediateOnly;
        return this;
    }

    public GitHubTeamChildTeamsFilterBuilder orderBy(final GitHubTeamOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubTeamChildTeamsFilterBuilder userLogins(final List<String> userLogins) {
        this.userLogins = userLogins;
        return this;
    }

    public GitHubTeamChildTeamsFilter build() {
        return new GitHubTeamChildTeamsFilter(immediateOnly, orderBy, userLogins);
    }
}
