package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder builder(final GitHubUpdateEnterpriseOrganizationProjectsSettingInput from) {
        return new GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseOrganizationProjectsSettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseOrganizationProjectsSettingInput build() {
        return new GitHubUpdateEnterpriseOrganizationProjectsSettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
