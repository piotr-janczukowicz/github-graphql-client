package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUserAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubUserAvatarUrlFilterBuilder() {}

    public static GitHubUserAvatarUrlFilterBuilder builder() {
        return new GitHubUserAvatarUrlFilterBuilder();
    }

    public static GitHubUserAvatarUrlFilterBuilder builder(final GitHubUserAvatarUrlFilter from) {
        return new GitHubUserAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubUserAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubUserAvatarUrlFilter build() {
        return new GitHubUserAvatarUrlFilter(size);
    }
}
