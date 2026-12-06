package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBotAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubBotAvatarUrlFilterBuilder() {}

    public static GitHubBotAvatarUrlFilterBuilder builder() {
        return new GitHubBotAvatarUrlFilterBuilder();
    }

    public static GitHubBotAvatarUrlFilterBuilder builder(final GitHubBotAvatarUrlFilter from) {
        return new GitHubBotAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubBotAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubBotAvatarUrlFilter build() {
        return new GitHubBotAvatarUrlFilter(size);
    }
}
