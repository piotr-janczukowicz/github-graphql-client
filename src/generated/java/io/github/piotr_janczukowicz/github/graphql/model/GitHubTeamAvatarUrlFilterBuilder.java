package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTeamAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubTeamAvatarUrlFilterBuilder() {}

    public static GitHubTeamAvatarUrlFilterBuilder builder() {
        return new GitHubTeamAvatarUrlFilterBuilder();
    }

    public static GitHubTeamAvatarUrlFilterBuilder builder(final GitHubTeamAvatarUrlFilter from) {
        return new GitHubTeamAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubTeamAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubTeamAvatarUrlFilter build() {
        return new GitHubTeamAvatarUrlFilter(size);
    }
}
