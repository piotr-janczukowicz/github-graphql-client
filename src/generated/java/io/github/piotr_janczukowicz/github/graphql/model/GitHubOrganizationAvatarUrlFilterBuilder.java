package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubOrganizationAvatarUrlFilterBuilder {

    private Integer size;

    private GitHubOrganizationAvatarUrlFilterBuilder() {}

    public static GitHubOrganizationAvatarUrlFilterBuilder builder() {
        return new GitHubOrganizationAvatarUrlFilterBuilder();
    }

    public static GitHubOrganizationAvatarUrlFilterBuilder builder(final GitHubOrganizationAvatarUrlFilter from) {
        return new GitHubOrganizationAvatarUrlFilterBuilder()
                .size(from.size());
    }

    public GitHubOrganizationAvatarUrlFilterBuilder size(final Integer size) {
        this.size = size;
        return this;
    }

    public GitHubOrganizationAvatarUrlFilter build() {
        return new GitHubOrganizationAvatarUrlFilter(size);
    }
}
