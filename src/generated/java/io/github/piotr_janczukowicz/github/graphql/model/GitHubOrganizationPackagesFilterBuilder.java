package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubOrganizationPackagesFilterBuilder {

    private List<String> names;
    private GitHubPackageOrder orderBy;
    private GitHubPackageType packageType;
    private String repositoryId;

    private GitHubOrganizationPackagesFilterBuilder() {}

    public static GitHubOrganizationPackagesFilterBuilder builder() {
        return new GitHubOrganizationPackagesFilterBuilder();
    }

    public static GitHubOrganizationPackagesFilterBuilder builder(final GitHubOrganizationPackagesFilter from) {
        return new GitHubOrganizationPackagesFilterBuilder()
                .names(from.names())
                .orderBy(from.orderBy())
                .packageType(from.packageType())
                .repositoryId(from.repositoryId());
    }

    public GitHubOrganizationPackagesFilterBuilder names(final List<String> names) {
        this.names = names;
        return this;
    }

    public GitHubOrganizationPackagesFilterBuilder orderBy(final GitHubPackageOrder orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitHubOrganizationPackagesFilterBuilder packageType(final GitHubPackageType packageType) {
        this.packageType = packageType;
        return this;
    }

    public GitHubOrganizationPackagesFilterBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubOrganizationPackagesFilter build() {
        return new GitHubOrganizationPackagesFilter(names, orderBy, packageType, repositoryId);
    }
}
