package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubStatusContextAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubStatusContextAvatarUrlFilterBuilder() {}

    public static GitHubStatusContextAvatarUrlFilterBuilder builder() {
        return new GitHubStatusContextAvatarUrlFilterBuilder();
    }

    public static GitHubStatusContextAvatarUrlFilterBuilder builder(final GitHubStatusContextAvatarUrlFilter from) {
        return new GitHubStatusContextAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubStatusContextAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubStatusContextAvatarUrlFilter build() {
        return new GitHubStatusContextAvatarUrlFilter(size);
    }
}
