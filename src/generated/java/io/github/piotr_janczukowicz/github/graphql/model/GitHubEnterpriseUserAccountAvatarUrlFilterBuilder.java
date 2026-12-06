package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseUserAccountAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubEnterpriseUserAccountAvatarUrlFilterBuilder() {}

    public static GitHubEnterpriseUserAccountAvatarUrlFilterBuilder builder() {
        return new GitHubEnterpriseUserAccountAvatarUrlFilterBuilder();
    }

    public static GitHubEnterpriseUserAccountAvatarUrlFilterBuilder builder(final GitHubEnterpriseUserAccountAvatarUrlFilter from) {
        return new GitHubEnterpriseUserAccountAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubEnterpriseUserAccountAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubEnterpriseUserAccountAvatarUrlFilter build() {
        return new GitHubEnterpriseUserAccountAvatarUrlFilter(size);
    }
}
