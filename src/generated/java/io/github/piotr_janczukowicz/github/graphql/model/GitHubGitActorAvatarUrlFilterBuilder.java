package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGitActorAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubGitActorAvatarUrlFilterBuilder() {}

    public static GitHubGitActorAvatarUrlFilterBuilder builder() {
        return new GitHubGitActorAvatarUrlFilterBuilder();
    }

    public static GitHubGitActorAvatarUrlFilterBuilder builder(final GitHubGitActorAvatarUrlFilter from) {
        return new GitHubGitActorAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubGitActorAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubGitActorAvatarUrlFilter build() {
        return new GitHubGitActorAvatarUrlFilter(size);
    }
}
