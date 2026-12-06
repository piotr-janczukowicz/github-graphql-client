package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder builder(final GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInput from) {
        return new GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInput build() {
        return new GitHubUpdateEnterpriseMembersCanInviteCollaboratorsSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
