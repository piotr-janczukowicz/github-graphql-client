package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder builder(final GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInput from) {
        return new GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInput build() {
        return new GitHubUpdateEnterpriseMembersCanDeleteRepositoriesSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
