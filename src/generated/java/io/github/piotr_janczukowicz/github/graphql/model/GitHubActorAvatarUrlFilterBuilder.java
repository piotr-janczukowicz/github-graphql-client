package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActorAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubActorAvatarUrlFilterBuilder() {}

    public static GitHubActorAvatarUrlFilterBuilder builder() {
        return new GitHubActorAvatarUrlFilterBuilder();
    }

    public static GitHubActorAvatarUrlFilterBuilder builder(final GitHubActorAvatarUrlFilter from) {
        return new GitHubActorAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubActorAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubActorAvatarUrlFilter build() {
        return new GitHubActorAvatarUrlFilter(size);
    }
}
