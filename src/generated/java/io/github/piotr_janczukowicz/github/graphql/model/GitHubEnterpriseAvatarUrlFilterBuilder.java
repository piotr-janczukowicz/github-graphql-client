package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubEnterpriseAvatarUrlFilterBuilder() {}

    public static GitHubEnterpriseAvatarUrlFilterBuilder builder() {
        return new GitHubEnterpriseAvatarUrlFilterBuilder();
    }

    public static GitHubEnterpriseAvatarUrlFilterBuilder builder(final GitHubEnterpriseAvatarUrlFilter from) {
        return new GitHubEnterpriseAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubEnterpriseAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubEnterpriseAvatarUrlFilter build() {
        return new GitHubEnterpriseAvatarUrlFilter(size);
    }
}
