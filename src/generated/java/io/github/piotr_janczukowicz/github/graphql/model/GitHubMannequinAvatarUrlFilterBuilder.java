package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMannequinAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubMannequinAvatarUrlFilterBuilder() {}

    public static GitHubMannequinAvatarUrlFilterBuilder builder() {
        return new GitHubMannequinAvatarUrlFilterBuilder();
    }

    public static GitHubMannequinAvatarUrlFilterBuilder builder(final GitHubMannequinAvatarUrlFilter from) {
        return new GitHubMannequinAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubMannequinAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubMannequinAvatarUrlFilter build() {
        return new GitHubMannequinAvatarUrlFilter(size);
    }
}
