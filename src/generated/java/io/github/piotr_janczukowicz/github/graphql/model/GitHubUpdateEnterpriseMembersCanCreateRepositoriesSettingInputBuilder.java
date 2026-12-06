package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private Boolean membersCanCreateInternalRepositories;
    private Boolean membersCanCreatePrivateRepositories;
    private Boolean membersCanCreatePublicRepositories;
    private Boolean membersCanCreateRepositoriesPolicyEnabled;
    private GitHubEnterpriseMembersCanCreateRepositoriesSettingValue settingValue;

    private GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder builder(final GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInput from) {
        return new GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .membersCanCreateInternalRepositories(from.membersCanCreateInternalRepositories())
                .membersCanCreatePrivateRepositories(from.membersCanCreatePrivateRepositories())
                .membersCanCreatePublicRepositories(from.membersCanCreatePublicRepositories())
                .membersCanCreateRepositoriesPolicyEnabled(from.membersCanCreateRepositoriesPolicyEnabled())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder membersCanCreateInternalRepositories(final Boolean membersCanCreateInternalRepositories) {
        this.membersCanCreateInternalRepositories = membersCanCreateInternalRepositories;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder membersCanCreatePrivateRepositories(final Boolean membersCanCreatePrivateRepositories) {
        this.membersCanCreatePrivateRepositories = membersCanCreatePrivateRepositories;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder membersCanCreatePublicRepositories(final Boolean membersCanCreatePublicRepositories) {
        this.membersCanCreatePublicRepositories = membersCanCreatePublicRepositories;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder membersCanCreateRepositoriesPolicyEnabled(final Boolean membersCanCreateRepositoriesPolicyEnabled) {
        this.membersCanCreateRepositoriesPolicyEnabled = membersCanCreateRepositoriesPolicyEnabled;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInputBuilder settingValue(final GitHubEnterpriseMembersCanCreateRepositoriesSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInput build() {
        return new GitHubUpdateEnterpriseMembersCanCreateRepositoriesSettingInput(clientMutationId, enterpriseId, membersCanCreateInternalRepositories, membersCanCreatePrivateRepositories, membersCanCreatePublicRepositories, membersCanCreateRepositoriesPolicyEnabled, settingValue);
    }
}
