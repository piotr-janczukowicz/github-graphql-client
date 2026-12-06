package io.github.piotr_janczukowicz.github.graphql.model;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder {

    private String clientMutationId;
    private String enterpriseId;
    private GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue policyValue;
    private GitHubEnterpriseEnabledDisabledSettingValue settingValue;

    private GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder() {}

    public static GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder builder() {
        return new GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder();
    }

    public static GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder builder(final GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInput from) {
        return new GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder()
                .clientMutationId(from.clientMutationId())
                .enterpriseId(from.enterpriseId())
                .policyValue(from.policyValue())
                .settingValue(from.settingValue());
    }

    public GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder clientMutationId(final String clientMutationId) {
        this.clientMutationId = clientMutationId;
        return this;
    }

    public GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder enterpriseId(final String enterpriseId) {
        this.enterpriseId = enterpriseId;
        return this;
    }

    public GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder policyValue(final GitHubEnterpriseAllowPrivateRepositoryForkingPolicyValue policyValue) {
        this.policyValue = policyValue;
        return this;
    }

    public GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInputBuilder settingValue(final GitHubEnterpriseEnabledDisabledSettingValue settingValue) {
        this.settingValue = settingValue;
        return this;
    }

    public GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInput build() {
        return new GitHubUpdateEnterpriseAllowPrivateRepositoryForkingSettingInput(clientMutationId, enterpriseId, policyValue, settingValue);
    }
}
