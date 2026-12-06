package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseDeployKeySettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseDeployKeySettingInputBuilder() {}

    public static GitHubUpdateEnterpriseDeployKeySettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseDeployKeySettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseDeployKeySettingInputBuilder builder(final GitHubUpdateEnterpriseDeployKeySettingInput from) {
        return new GitHubUpdateEnterpriseDeployKeySettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseDeployKeySettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseDeployKeySettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseDeployKeySettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseDeployKeySettingInput build() {
        return new GitHubUpdateEnterpriseDeployKeySettingInput(clientMutationId, enterpriseId, settingValue);
    }
}
