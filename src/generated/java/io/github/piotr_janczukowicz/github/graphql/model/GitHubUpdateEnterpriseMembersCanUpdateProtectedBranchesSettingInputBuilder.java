package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder builder(final GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInput from) {
        return new GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInput build() {
        return new GitHubUpdateEnterpriseMembersCanUpdateProtectedBranchesSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
