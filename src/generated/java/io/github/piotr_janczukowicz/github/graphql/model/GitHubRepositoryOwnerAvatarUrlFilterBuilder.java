package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryOwnerAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubRepositoryOwnerAvatarUrlFilterBuilder() {}

    public static GitHubRepositoryOwnerAvatarUrlFilterBuilder builder() {
        return new GitHubRepositoryOwnerAvatarUrlFilterBuilder();
    }

    public static GitHubRepositoryOwnerAvatarUrlFilterBuilder builder(final GitHubRepositoryOwnerAvatarUrlFilter from) {
        return new GitHubRepositoryOwnerAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubRepositoryOwnerAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubRepositoryOwnerAvatarUrlFilter build() {
        return new GitHubRepositoryOwnerAvatarUrlFilter(size);
    }
}
