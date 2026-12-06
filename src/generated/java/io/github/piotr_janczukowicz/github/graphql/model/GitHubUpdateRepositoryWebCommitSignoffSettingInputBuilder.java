package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder {

    private String clientMutationId;
    private String repositoryId;
    private Boolean webCommitSignoffRequired;

    private GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder() {}

    public static GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder builder() {
        return new GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder();
    }

    public static GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder builder(final GitHubUpdateRepositoryWebCommitSignoffSettingInput from) {
        return new GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .repositoryId(from.repositoryId())
                .webCommitSignoffRequired(from.webCommitSignoffRequired());
    }

    public GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder repositoryId(final String repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubUpdateRepositoryWebCommitSignoffSettingInputBuilder webCommitSignoffRequired(final Boolean webCommitSignoffRequired) {
        this.webCommitSignoffRequired = webCommitSignoffRequired;
        return this;
    }

    public GitHubUpdateRepositoryWebCommitSignoffSettingInput build() {
        return new GitHubUpdateRepositoryWebCommitSignoffSettingInput(clientMutationId, repositoryId, webCommitSignoffRequired);
    }
}
