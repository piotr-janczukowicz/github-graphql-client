package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRepositoryPackagesFilterBuilder {

    private List<String> names;
    private GitHubPackageOrder orderBy;
    private GitHubPackageType packageType;
    private String repositoryId;

    private GitHubRepositoryPackagesFilterBuilder() {}

    public static GitHubRepositoryPackagesFilterBuilder builder() {
        return new GitHubRepositoryPackagesFilterBuilder();
    }

    public static GitHubRepositoryPackagesFilterBuilder builder(final GitHubRepositoryPackagesFilter from) {
        return new GitHubRepositoryPackagesFilterBuilder()
                .names(from.names())
                .orderBy(from.orderBy())
                .packageType(from.packageType())
                .repositoryId(from.repositoryId());
    }

    public GitHubRepositoryPackagesFilterBuilder names(final List<String> names) {
        this.names = names;
        return this;
    }

    public GitHubRepositoryPackagesFilterBuilder orderBy(final GitHubPackageOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubRepositoryPackagesFilterBuilder packageType(final GitHubPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubRepositoryPackagesFilterBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubRepositoryPackagesFilter build() {
        return new GitHubRepositoryPackagesFilter(names, orderBy, packageType, repositoryId);
    }
}
