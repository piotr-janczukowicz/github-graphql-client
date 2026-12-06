package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeletePackageVersionInputBuilder {

    private String clientMutationId;
    private String packageVersionId;

    private GitHubDeletePackageVersionInputBuilder() {}

    public static GitHubDeletePackageVersionInputBuilder builder() {
        return new GitHubDeletePackageVersionInputBuilder();
    }

    public static GitHubDeletePackageVersionInputBuilder builder(final GitHubDeletePackageVersionInput from) {
        return new GitHubDeletePackageVersionInputBuilder()
                .clientMutationId(from.clientMutationId())
                .packageVersionId(from.packageVersionId());
    }

    public GitHubDeletePackageVersionInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubDeletePackageVersionInputBuilder packageVersionId(final String packageVersionId) {
        this.packageVersionId = packageVersionId;
        return this;
    }

    public GitHubDeletePackageVersionInput build() {
        return new GitHubDeletePackageVersionInput(clientMutationId, packageVersionId);
    }
}
