package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder() {}

    public static GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder builder(final GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInput from) {
        return new GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInput build() {
        return new GitHubUpdateEnterpriseMembersCanChangeRepositoryVisibilitySettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
