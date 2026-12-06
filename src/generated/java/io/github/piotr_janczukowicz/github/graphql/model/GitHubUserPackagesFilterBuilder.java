package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUserPackagesFilterBuilder {

    private List<String> names;
    private GitHubPackageOrder orderBy;
    private GitHubPackageType packageType;
    private String repositoryId;

    private GitHubUserPackagesFilterBuilder() {}

    public static GitHubUserPackagesFilterBuilder builder() {
        return new GitHubUserPackagesFilterBuilder();
    }

    public static GitHubUserPackagesFilterBuilder builder(final GitHubUserPackagesFilter from) {
        return new GitHubUserPackagesFilterBuilder()
                .names(from.names())
                .orderBy(from.orderBy())
                .packageType(from.packageType())
                .repositoryId(from.repositoryId());
    }

    public GitHubUserPackagesFilterBuilder names(final List<String> names) {
        this.names = names;
        return this;
    }

    public GitHubUserPackagesFilterBuilder orderBy(final GitHubPackageOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubUserPackagesFilterBuilder packageType(final GitHubPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubUserPackagesFilterBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUserPackagesFilter build() {
        return new GitHubUserPackagesFilter(names, orderBy, packageType, repositoryId);
    }
}
